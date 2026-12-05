package com.example.iglesiago.ui.Mensaje;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.example.iglesiago.model.Consulta;
import com.example.iglesiago.request.ApiClient;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MensajesViewModel extends AndroidViewModel {

    private final MutableLiveData<List<Consulta>> listaConsultas = new MutableLiveData<>();
    private final MutableLiveData<String> mensajeError = new MutableLiveData<>();
    private final Context context;

    public MensajesViewModel(@NonNull Application application) {
        super(application);
        this.context = application.getApplicationContext();
    }

    public LiveData<List<Consulta>> getListaConsultas() {
        return listaConsultas;
    }

    public LiveData<String> getMensajeError() {
        return mensajeError;
    }

    public void obtenerConsultas() {
        String token = ApiClient.leerToken(context);

        ApiClient.getApiIglesiaGo().getConsultas(token).enqueue(new Callback<List<Consulta>>() {
            @Override
            public void onResponse(Call<List<Consulta>> call, Response<List<Consulta>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    listaConsultas.setValue(response.body());
                } else {
                    mensajeError.setValue("Error al cargar mensajes: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<List<Consulta>> call, Throwable t) {
                mensajeError.setValue("Fallo de conexión con la API");
            }
        });
    }
}