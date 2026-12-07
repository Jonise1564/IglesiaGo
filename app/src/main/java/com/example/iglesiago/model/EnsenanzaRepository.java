package com.example.iglesiago.model;

import com.example.iglesiago.request.ApiClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class EnsenanzaRepository {

    public interface EnsenanzasCallback {
        void onSuccess(List<Ensenanza> ensenanzas);
        void onError(String mensajeError);
    }

    public void obtenerEnsenanzas(EnsenanzasCallback callback) {
        ApiClient.getApiIglesiaGo().obtenerEnsenanzas().enqueue(new Callback<List<Ensenanza>>() {
            @Override
            public void onResponse(Call<List<Ensenanza>> call, Response<List<Ensenanza>> response) {
                if (callback == null) return;

                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError("Error en respuesta: " + response.code());
                }
            }

            @Override
            public void onFailure(Call<List<Ensenanza>> call, Throwable t) {
                if (callback == null) return;

                String detalle = (t != null && t.getMessage() != null && !t.getMessage().trim().isEmpty())
                        ? t.getMessage().trim()
                        : "Error de conexión";
                callback.onError("Fallo de conexión: " + detalle);
            }
        });
    }
}