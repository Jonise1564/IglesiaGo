package com.example.iglesiago.ui.Contacto;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.example.iglesiago.model.Consulta;
import com.example.iglesiago.request.ApiClient;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ContactoViewModel extends AndroidViewModel {

    private final MutableLiveData<Boolean> mEnvioExitoso = new MutableLiveData<>();
    private final MutableLiveData<String> mError = new MutableLiveData<>();
    private final MutableLiveData<Boolean> mCargando = new MutableLiveData<>();

    public ContactoViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<Boolean> getEnvioExitoso() { return mEnvioExitoso; }
    public LiveData<String> getError() { return mError; }
    public LiveData<Boolean> getCargando() { return mCargando; }

    public void enviarConsulta(String nombre, String telefono, String email, String mensaje) {
        if (nombre.isEmpty() || email.isEmpty() || mensaje.isEmpty()) {
            mError.setValue("Por favor, completa los campos obligatorios");
            return;
        }

        mCargando.setValue(true);

        Consulta nuevaConsulta = new Consulta();
        nuevaConsulta.setNombreRemitente(nombre);
        nuevaConsulta.setTelefono(telefono); // Ahora incluimos el teléfono
        nuevaConsulta.setMail(email);
        nuevaConsulta.setMensaje(mensaje);

        String token = ApiClient.leerToken(getApplication());

        //ApiClient.getApiIglesiaGo().enviarConsulta(token, nuevaConsulta).enqueue(new Callback<ResponseBody>() {
        ApiClient.getApiIglesiaGo().enviarConsulta( nuevaConsulta).enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                mCargando.setValue(false);
                if (response.isSuccessful()) {
                    mEnvioExitoso.setValue(true);
                } else {
                    mError.setValue("Error del servidor: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                mCargando.setValue(false);
                mError.setValue("Error de conexión");
            }
        });
    }
}