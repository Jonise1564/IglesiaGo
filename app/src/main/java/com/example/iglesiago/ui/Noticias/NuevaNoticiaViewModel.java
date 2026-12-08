package com.example.iglesiago.ui.Noticias;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.webkit.MimeTypeMap;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.iglesiago.model.Noticia;
import com.example.iglesiago.request.ApiClient;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class NuevaNoticiaViewModel extends ViewModel {

    private static final long MAX_BYTES = 5L * 1024L * 1024L; // 5 MB

    private final MutableLiveData<Uri> mImagenUri = new MutableLiveData<>(null);
    private final MutableLiveData<Boolean> mGuardando = new MutableLiveData<>(false);
    private final MutableLiveData<String> mError = new MutableLiveData<>(null);
    private final MutableLiveData<Noticia> mNoticiaCreada = new MutableLiveData<>(null);

    public LiveData<Uri> getImagenUri() {
        return mImagenUri;
    }

    public LiveData<Boolean> getGuardando() {
        return mGuardando;
    }

    public LiveData<String> getError() {
        return mError;
    }

    public LiveData<Noticia> getNoticiaCreada() {
        return mNoticiaCreada;
    }

    public void seleccionarImagen(Uri uri) {
        mImagenUri.setValue(uri);
    }

    public void limpiarImagen() {
        mImagenUri.setValue(null);
    }

    public void limpiarError() {
        mError.setValue(null);
    }

    public void crearNoticia(Context context, String cuerpoTexto) {
        if (Boolean.TRUE.equals(mGuardando.getValue())) return;

        String cuerpoLimpio = cuerpoTexto != null ? cuerpoTexto.trim() : "";
        if (cuerpoLimpio.isEmpty()) {
            mError.setValue("El cuerpo de la noticia es obligatorio.");
            return;
        }

        if (context == null) {
            mError.setValue("Contexto no disponible.");
            return;
        }

        String token = ApiClient.leerToken(context);
        if (token == null || token.trim().isEmpty()) {
            mError.setValue("Sesión no iniciada o token faltante.");
            return;
        }

        MultipartBody.Part parteImagen = null;
        Uri uriActual = mImagenUri.getValue();
        if (uriActual != null) {
            try {
                parteImagen = construirParteImagen(context.getContentResolver(), uriActual);
            } catch (IllegalArgumentException e) {
                mError.setValue(e.getMessage());
                return;
            } catch (IOException e) {
                mError.setValue("No se pudo leer la imagen seleccionada.");
                return;
            }
        }

        mGuardando.setValue(true);
        mError.setValue(null);

//        MediaType textPlain = MediaType.parse("text/plain; charset=utf-8");
//        RequestBody bodyCuerpo = RequestBody.create(cuerpoLimpio, textPlain);
//        RequestBody bodyFecha = RequestBody.create(obtenerFechaIsoActual(), textPlain);
//        RequestBody bodyImagenPortada = RequestBody.create("", textPlain);


        MediaType textPlain = MediaType.parse("text/plain; charset=utf-8");
        RequestBody bodyCuerpo = RequestBody.create(textPlain, cuerpoLimpio);
        RequestBody bodyFecha = RequestBody.create(textPlain, obtenerFechaIsoActual());
        RequestBody bodyImagenPortada = RequestBody.create(textPlain, "");

        ApiClient.getApiIglesiaGo()
                .crearNoticia(token, bodyCuerpo, bodyFecha, bodyImagenPortada, parteImagen)
                .enqueue(new Callback<Noticia>() {
                    @Override
                    public void onResponse(Call<Noticia> call, Response<Noticia> response) {
                        mGuardando.setValue(false);

                        if (response.isSuccessful() && response.body() != null) {
                            mNoticiaCreada.setValue(response.body());
                        } else if (response.code() == 401 || response.code() == 403) {
                            mError.setValue("No tenés permisos de Administrador para crear noticias.");
                        } else {
                            String detalleError = "";
                            try {
                                if (response.errorBody() != null) {
                                    detalleError = response.errorBody().string();
                                }
                            } catch (IOException ignored) {
                            }
                            mError.setValue("No se pudo crear la noticia (código " + response.code() + ")" +
                                    (!detalleError.isEmpty() ? ": " + detalleError : "."));
                        }
                    }

                    @Override
                    public void onFailure(Call<Noticia> call, Throwable t) {
                        mGuardando.setValue(false);
                        mError.setValue("Error de conexión: " + (t.getMessage() != null ? t.getMessage() : "sin red"));
                    }
                });
    }

    private MultipartBody.Part construirParteImagen(ContentResolver resolver, Uri uri) throws IOException {
        String mimeType = resolver.getType(uri);
        if (mimeType == null || mimeType.trim().isEmpty()) {
            mimeType = "image/jpeg";
        }

        byte[] bytes = leerBytes(resolver, uri);
        if (bytes.length == 0) {
            throw new IllegalArgumentException("El archivo de imagen está vacío.");
        }
        if (bytes.length > MAX_BYTES) {
            throw new IllegalArgumentException("La imagen no puede superar los 5 MB.");
        }

        String extension = MimeTypeMap.getSingleton().getExtensionFromMimeType(mimeType);
        if (extension == null || extension.trim().isEmpty()) {
            extension = "jpg";
        }

        String nombreArchivo = "portada_" + System.currentTimeMillis() + "." + extension;
        RequestBody requestFile = RequestBody.create(MediaType.parse(mimeType), bytes);
        return MultipartBody.Part.createFormData("Imagen", nombreArchivo, requestFile);
    }

    private byte[] leerBytes(ContentResolver resolver, Uri uri) throws IOException {
        try (InputStream inputStream = resolver.openInputStream(uri);
             ByteArrayOutputStream buffer = new ByteArrayOutputStream()) {
            if (inputStream == null) {
                throw new IOException("Stream nulo");
            }
            byte[] chunk = new byte[8192];
            int leidos;
            while ((leidos = inputStream.read(chunk)) != -1) {
                buffer.write(chunk, 0, leidos);
            }
            return buffer.toByteArray();
        }
    }

    private String obtenerFechaIsoActual() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault());
        return sdf.format(new Date());
    }
}