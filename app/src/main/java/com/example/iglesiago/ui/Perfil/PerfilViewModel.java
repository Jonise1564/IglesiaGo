package com.example.iglesiago.ui.Perfil;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.iglesiago.model.CambiarPasswordPerfilDto;
import com.example.iglesiago.request.ApiClient;
import com.example.iglesiago.request.IglesiaGoService;

import org.json.JSONObject;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PerfilViewModel extends ViewModel {

    private final MutableLiveData<com.example.iglesiago.ui.Perfil.PerfilUsuario> perfilLiveData = new MutableLiveData<>();
    private final MutableLiveData<Boolean> cargandoLiveData = new MutableLiveData<>(false);
    private final MutableLiveData<Boolean> passwordActualizadaLiveData = new MutableLiveData<>(false);
    private final MutableLiveData<String> mensajeEstadoLiveData = new MutableLiveData<>();

    private final IglesiaGoService apiService;

    public PerfilViewModel() {
        this.apiService = ApiClient.getApiIglesiaGo();
    }

    public LiveData<com.example.iglesiago.ui.Perfil.PerfilUsuario> getPerfil() {
        return perfilLiveData;
    }

    public LiveData<Boolean> getCargando() {
        return cargandoLiveData;
    }

    public LiveData<Boolean> getPasswordActualizada() {
        return passwordActualizadaLiveData;
    }

    public LiveData<String> getMensajeEstado() {
        return mensajeEstadoLiveData;
    }

    public void cargarPerfil(String bearerToken, int usuarioId) {
        if (bearerToken == null || bearerToken.trim().isEmpty()) {
            mensajeEstadoLiveData.setValue("Sesión no iniciada");
            return;
        }
        if (usuarioId <= 0) {
            mensajeEstadoLiveData.setValue("No se encontró el ID del usuario en la sesión");
            return;
        }

        cargandoLiveData.setValue(true);
        apiService.obtenerPerfilPorUsuario(bearerToken, usuarioId).enqueue(new Callback<com.example.iglesiago.ui.Perfil.PerfilUsuario>() {
            @Override
            public void onResponse(Call<com.example.iglesiago.ui.Perfil.PerfilUsuario> call, Response<com.example.iglesiago.ui.Perfil.PerfilUsuario> response) {
                cargandoLiveData.setValue(false);
                if (response.isSuccessful() && response.body() != null) {
                    perfilLiveData.setValue(response.body());
                } else {
                    mensajeEstadoLiveData.setValue("No se pudo cargar el perfil (código " + response.code() + ")");
                }
            }

            @Override
            public void onFailure(Call<com.example.iglesiago.ui.Perfil.PerfilUsuario> call, Throwable t) {
                cargandoLiveData.setValue(false);
                mensajeEstadoLiveData.setValue("Error de conexión: " + t.getMessage());
            }
        });
    }

    public void actualizarPerfil(String bearerToken, int usuarioId, com.example.iglesiago.ui.Perfil.PerfilUsuario perfilEditado) {
        if (bearerToken == null || bearerToken.trim().isEmpty() || usuarioId <= 0) {
            mensajeEstadoLiveData.setValue("Sesión o usuario no válido");
            return;
        }

        cargandoLiveData.setValue(true);
        apiService.actualizarPerfilPorUsuario(bearerToken, usuarioId, perfilEditado).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                cargandoLiveData.setValue(false);
                if (response.isSuccessful()) {
                    perfilLiveData.setValue(perfilEditado);
                    mensajeEstadoLiveData.setValue("Perfil actualizado correctamente");
                } else {
                    mensajeEstadoLiveData.setValue("Error al guardar (código " + response.code() + ")");
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                cargandoLiveData.setValue(false);
                mensajeEstadoLiveData.setValue("Error de red al guardar: " + t.getMessage());
            }
        });
    }

    public void cambiarPassword(String bearerToken, int usuarioId, String passwordActual, String nuevaPassword, String confirmarPassword) {
        if (bearerToken == null || bearerToken.trim().isEmpty() || usuarioId <= 0) {
            mensajeEstadoLiveData.setValue("Sesión no válida");
            return;
        }

        passwordActualizadaLiveData.setValue(false);
        CambiarPasswordPerfilDto dto = new CambiarPasswordPerfilDto(passwordActual, nuevaPassword, confirmarPassword);
        cargandoLiveData.setValue(true);

        apiService.cambiarPasswordPerfil(bearerToken, usuarioId, dto).enqueue(new Callback<ResponseBody>() {
            @Override
            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                cargandoLiveData.setValue(false);
                if (response.isSuccessful()) {
                    passwordActualizadaLiveData.setValue(true);
                    mensajeEstadoLiveData.setValue("Contraseña actualizada correctamente");
                } else {
                    String mensajeError = "No se pudo cambiar la contraseña (código " + response.code() + ")";
                    try {
                        if (response.errorBody() != null) {
                            String bodyStr = response.errorBody().string();
                            JSONObject errJson = new JSONObject(bodyStr);
                            if (errJson.has("mensaje")) {
                                mensajeError = errJson.getString("mensaje");
                            }
                        }
                    } catch (Exception ignored) {
                    }
                    mensajeEstadoLiveData.setValue(mensajeError);
                }
            }

            @Override
            public void onFailure(Call<ResponseBody> call, Throwable t) {
                cargandoLiveData.setValue(false);
                mensajeEstadoLiveData.setValue("Error de conexión: " + t.getMessage());
            }


        });


    }
    public void limpiarMensajeEstado() {
        mensajeEstadoLiveData.setValue(null);
    }
}