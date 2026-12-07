package com.example.iglesiago.model;

import com.example.iglesiago.request.ApiClient;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class NoticiaRepository {

    public interface NoticiasCallback {
        void onSuccess(List<Noticia> noticias);
        void onError(String mensajeError);
    }

    public void obtenerNoticias(NoticiasCallback callback) {
        ApiClient.getApiIglesiaGo().obtenerNoticias().enqueue(new Callback<List<Noticia>>() {
            @Override
            public void onResponse(Call<List<Noticia>> call, Response<List<Noticia>> response) {
                if (callback == null) return;

                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError("Error al cargar noticias (" + response.code() + ")");
                }
            }

            @Override
            public void onFailure(Call<List<Noticia>> call, Throwable t) {
                if (callback == null) return;

                String detalle = (t != null && t.getMessage() != null && !t.getMessage().trim().isEmpty())
                        ? t.getMessage().trim()
                        : "Error de conexión";
                callback.onError("Fallo de conexión: " + detalle);
            }
        });
    }
}