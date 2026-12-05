//package com.example.iglesiago.ui.Mensaje;
//
//import androidx.lifecycle.LiveData;
//import androidx.lifecycle.MutableLiveData;
//import androidx.lifecycle.ViewModel;
//
//public class DetalleMensajeViewModel extends ViewModel {
//
//    private final MutableLiveData<String> nombre = new MutableLiveData<>();
//    private final MutableLiveData<String> mensajeOriginal = new MutableLiveData<>();
//    private final MutableLiveData<String> emailDestino = new MutableLiveData<>();
//    private final MutableLiveData<String> errorValidacion = new MutableLiveData<>();
//    private int idConsulta;
//
//    public void cargarDatos(String n, String m, String e) {
//        nombre.setValue(n);
//        mensajeOriginal.setValue(m);
//        emailDestino.setValue(e);
//    }
//
//    // Setter y Getter para el ID, fundamental para la base de datos MySQL
//    public void setIdConsulta(int id) {
//        this.idConsulta = id;
//    }
//
//    public int getIdConsulta() {
//        return idConsulta;
//    }
//
//    public LiveData<String> getNombre() { return nombre; }
//    public LiveData<String> getMensajeOriginal() { return mensajeOriginal; }
//    public LiveData<String> getEmailDestino() { return emailDestino; }
//    public LiveData<String> getErrorValidacion() { return errorValidacion; }
//
//    public boolean validarRespuesta(String respuesta) {
//        if (respuesta == null || respuesta.trim().isEmpty()) {
//            errorValidacion.setValue("Escribí una respuesta primero");
//            return false;
//        }
//        // Limpiamos el error si la validación pasa
//        errorValidacion.setValue(null);
//        return true;
//    }
//}
//
//

package com.example.iglesiago.ui.Mensaje;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.example.iglesiago.model.MensajeConsulta;
import com.example.iglesiago.request.ApiClient;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DetalleMensajeViewModel extends AndroidViewModel {

    private final MutableLiveData<String> nombre = new MutableLiveData<>();
    private final MutableLiveData<String> mensajeOriginal = new MutableLiveData<>();
    private final MutableLiveData<String> errorValidacion = new MutableLiveData<>();
    private final MutableLiveData<Boolean> respuestaGuardada = new MutableLiveData<>();
    private final MutableLiveData<String> mensajeErrorApi = new MutableLiveData<>();

    private int idConsulta;
    private Context context;

    public DetalleMensajeViewModel(@NonNull Application application) {
        super(application);
        this.context = application.getApplicationContext();
    }

    public void cargarDatos(String n, String m) {
        nombre.setValue(n);
        mensajeOriginal.setValue(m);
    }

    public void setIdConsulta(int id) { this.idConsulta = id; }

    public LiveData<String> getNombre() { return nombre; }
    public LiveData<String> getMensajeOriginal() { return mensajeOriginal; }
    public LiveData<String> getErrorValidacion() { return errorValidacion; }
    public LiveData<Boolean> getRespuestaGuardada() { return respuestaGuardada; }
    public LiveData<String> getMensajeErrorApi() { return mensajeErrorApi; }

    public void enviarRespuesta(String cuerpoRespuesta) {
        if (cuerpoRespuesta == null || cuerpoRespuesta.trim().isEmpty()) {
            errorValidacion.setValue("Escribí una respuesta primero");
            return;
        }
        errorValidacion.setValue(null);

        String token = ApiClient.leerToken(context);
        MensajeConsulta respuesta = new MensajeConsulta(idConsulta, cuerpoRespuesta);
        respuesta.setTipoRemitente("Admin");

        ApiClient.getApiIglesiaGo().responderConsulta(token, respuesta).enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                if (response.isSuccessful()) {
                    respuestaGuardada.setValue(true);
                } else {
                    mensajeErrorApi.setValue("Error del servidor: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                mensajeErrorApi.setValue("Error de conexión con la API");
            }
        });
    }
}





