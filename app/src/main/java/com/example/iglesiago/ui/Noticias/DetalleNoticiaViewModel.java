//package com.example.iglesiago.ui.Noticias;
//
//import android.os.Bundle;
//
//import androidx.lifecycle.LiveData;
//import androidx.lifecycle.MutableLiveData;
//import androidx.lifecycle.ViewModel;
//
//public class DetalleNoticiaViewModel extends ViewModel {
//
//    public static class DetalleNoticiaUiState {
//        public final String titulo;
//        public final String contenido;
//        public final String imagenUrl;
//
//        public DetalleNoticiaUiState(String titulo, String contenido, String imagenUrl) {
//            this.titulo = titulo;
//            this.contenido = contenido;
//            this.imagenUrl = imagenUrl;
//        }
//    }
//
//    private final MutableLiveData<DetalleNoticiaUiState> mEstado = new MutableLiveData<>();
//
//    public LiveData<DetalleNoticiaUiState> getEstado() {
//        return mEstado;
//    }
//
//    public void cargarDesdeBundle(Bundle args) {
//        if (args == null) return;
//
//        String tituloRaw = args.getString("titulo", "");
//        String contenidoRaw = args.getString("contenido", "");
//        String imagenRaw = args.getString("imagenUrl", "");
//
//        String titulo = !tituloRaw.trim().isEmpty() ? tituloRaw.trim() : "Noticia";
//        String contenido = contenidoRaw.trim();
//        String imagenUrl = !imagenRaw.trim().isEmpty() ? imagenRaw.trim() : null;
//
//        mEstado.setValue(new DetalleNoticiaUiState(titulo, contenido, imagenUrl));
//    }
//}










package com.example.iglesiago.ui.Noticias;

import android.os.Bundle;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.iglesiago.request.ApiClient;

public class DetalleNoticiaViewModel extends ViewModel {

    public static class DetalleNoticiaUiState {
        public final String titulo;
        public final String contenido;
        public final String imagenUrl;

        public DetalleNoticiaUiState(String titulo, String contenido, String imagenUrl) {
            this.titulo = titulo;
            this.contenido = contenido;
            this.imagenUrl = imagenUrl;
        }
    }

    private final MutableLiveData<DetalleNoticiaUiState> mEstado = new MutableLiveData<>();

    public LiveData<DetalleNoticiaUiState> getEstado() {
        return mEstado;
    }

    public void cargarDesdeBundle(Bundle args) {
        if (args == null) return;

        String tituloRaw = args.getString("titulo", "");
        String contenidoRaw = args.getString("contenido", "");
        String imagenRaw = args.getString("imagenUrl", "");

        String titulo = !tituloRaw.trim().isEmpty() ? tituloRaw.trim() : "Noticia";
        String contenido = contenidoRaw.trim();
        String imagenUrl = resolverUrlImagen(imagenRaw);

        mEstado.setValue(new DetalleNoticiaUiState(titulo, contenido, imagenUrl));
    }

    private String resolverUrlImagen(String rawUrl) {
        if (rawUrl == null) {
            return null;
        }

        String limpia = rawUrl.trim();
        if (limpia.isEmpty()) {
            return null;
        }

        String baseSinBarra = ApiClient.URL_BASE.endsWith("/")
                ? ApiClient.URL_BASE.substring(0, ApiClient.URL_BASE.length() - 1)
                : ApiClient.URL_BASE;

        if (limpia.startsWith("http://localhost:5207") || limpia.startsWith("https://localhost:5207")) {
            return limpia.replaceFirst("^https?://localhost:5207", baseSinBarra);
        }

        if (limpia.startsWith("http://127.0.0.1:5207") || limpia.startsWith("https://127.0.0.1:5207")) {
            return limpia.replaceFirst("^https?://127\\.0\\.0\\.1:5207", baseSinBarra);
        }

        if (limpia.startsWith("http://") || limpia.startsWith("https://")) {
            return limpia;
        }

        if (limpia.startsWith("/")) {
            return baseSinBarra + limpia;
        }

        return baseSinBarra + "/" + limpia;
    }
}