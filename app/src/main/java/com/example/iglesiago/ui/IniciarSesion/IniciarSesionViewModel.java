////package com.example.iglesiago.ui.IniciarSesion;
////
////import android.app.Application;
////import android.widget.Toast;
////import androidx.annotation.NonNull;
////import androidx.lifecycle.AndroidViewModel;
////import androidx.lifecycle.LiveData;
////import androidx.lifecycle.MutableLiveData;
////
////import com.example.iglesiago.model.LoginResponse;
////import com.example.iglesiago.request.ApiClient;
////import com.example.iglesiago.request.LoginRequest;
////
////import retrofit2.Call;
////import retrofit2.Callback;
////import retrofit2.Response;
////
////public class IniciarSesionViewModel extends AndroidViewModel {
////
////    private MutableLiveData<String> mError = new MutableLiveData<>();
////    private MutableLiveData<Boolean> mLoginExitoso = new MutableLiveData<>();
////
////    public IniciarSesionViewModel(@NonNull Application application) {
////        super(application);
////    }
////
////    public LiveData<String> getError() {
////        return mError;
////    }
////
////    public LiveData<Boolean> getLoginExitoso() {
////        return mLoginExitoso;
////    }
////
////    public void login(String email, String password) {
////        // Validamos campos antes de llamar a la red
////        if (email.isEmpty() || password.isEmpty()) {
////            mError.setValue("Por favor, completa todos los campos");
////            return;
////        }
////
////        LoginRequest loginRequest = new LoginRequest(email, password);
////
////        ApiClient.getApiIglesiaGo().login(loginRequest).enqueue(new Callback<LoginResponse>() {
////            @Override
////            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
////                if (response.isSuccessful() && response.body() != null) {
////                    // Extraemos el token del objeto LoginResponse
////                    String token = response.body().getToken();
////
////                    // Guardamos el token usando la utilidad de tu ApiClient
////                    ApiClient.guardarToken(getApplication(), token);
////
////                    // Notificamos éxito a la vista para la navegación
////                    mLoginExitoso.setValue(true);
////
////                    Toast.makeText(getApplication(), "¡Bienvenido!", Toast.LENGTH_SHORT).show();
////                } else {
////                    // Si el servidor responde pero con error (401, 404, etc.)
////                    mError.setValue("Email o contraseña incorrectos");
////                }
////            }
////
////            @Override
////            public void onFailure(Call<LoginResponse> call, Throwable t) {
////                // Error de red (Server apagado, sin internet, etc.)
////                mError.setValue("Error de conexión: " + t.getMessage());
////            }
////        });
////    }
////}
//
//
//package com.example.iglesiago.ui.IniciarSesion;
//
//import android.app.Application;
//import android.content.Context;
//import android.content.SharedPreferences;
//import android.widget.Toast;
//
//import androidx.annotation.NonNull;
//import androidx.lifecycle.AndroidViewModel;
//import androidx.lifecycle.LiveData;
//import androidx.lifecycle.MutableLiveData;
//
//import com.example.iglesiago.model.LoginResponse;
//import com.example.iglesiago.request.ApiClient;
//import com.example.iglesiago.request.LoginRequest;
//
//import retrofit2.Call;
//import retrofit2.Callback;
//import retrofit2.Response;
//
//public class IniciarSesionViewModel extends AndroidViewModel {
//
//    private final MutableLiveData<String> mError = new MutableLiveData<>();
//    private final MutableLiveData<Boolean> mLoginExitoso = new MutableLiveData<>();
//    private final MutableLiveData<Boolean> mIngresoInvitado = new MutableLiveData<>();
//
//    public IniciarSesionViewModel(@NonNull Application application) {
//        super(application);
//    }
//
//    public LiveData<String> getError() {
//        return mError;
//    }
//
//    public LiveData<Boolean> getLoginExitoso() {
//        return mLoginExitoso;
//    }
//
//    public LiveData<Boolean> getIngresoInvitado() {
//        return mIngresoInvitado;
//    }
//
//    public void login(String email, String password) {
//        if (email.isEmpty() || password.isEmpty()) {
//            mError.setValue("Por favor, completa todos los campos");
//            return;
//        }
//
//        LoginRequest loginRequest = new LoginRequest(email, password);
//
//        ApiClient.getApiIglesiaGo().login(loginRequest).enqueue(new Callback<LoginResponse>() {
//            @Override
//            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
//                if (response.isSuccessful() && response.body() != null) {
//                    String token = response.body().getToken();
//
//                    ApiClient.guardarToken(getApplication(), token);
//                    setModoInvitado(false);
//
//                    mLoginExitoso.setValue(true);
//                    Toast.makeText(getApplication(), "¡Bienvenido!", Toast.LENGTH_SHORT).show();
//                } else {
//                    mError.setValue("Email o contraseña incorrectos");
//                }
//            }
//
//            @Override
//            public void onFailure(Call<LoginResponse> call, Throwable t) {
//                mError.setValue("Error de conexión: " + t.getMessage());
//            }
//        });
//    }
//
//    public void ingresarComoInvitado() {
//        ApiClient.guardarToken(getApplication(), null);
//        setModoInvitado(true);
//        mIngresoInvitado.setValue(true);
//        Toast.makeText(getApplication(), "Ingresaste como invitado", Toast.LENGTH_SHORT).show();
//    }
//
//    private void setModoInvitado(boolean esInvitado) {
//        SharedPreferences prefs = getApplication().getSharedPreferences("IglesiaGoPrefs", Context.MODE_PRIVATE);
//        prefs.edit().putBoolean("modoInvitado", esInvitado).apply();
//    }
//}




package com.example.iglesiago.ui.IniciarSesion;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.iglesiago.model.LoginResponse;
import com.example.iglesiago.request.ApiClient;
import com.example.iglesiago.request.LoginRequest;

import java.lang.reflect.Method;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class IniciarSesionViewModel extends AndroidViewModel {

    private static final String TAG = "IGLESIAGO_AUTH";

    private final MutableLiveData<String> mError = new MutableLiveData<>();
    private final MutableLiveData<Boolean> mLoginExitoso = new MutableLiveData<>();
    private final MutableLiveData<Boolean> mIngresoInvitado = new MutableLiveData<>();

    public IniciarSesionViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<String> getError() {
        return mError;
    }

    public LiveData<Boolean> getLoginExitoso() {
        return mLoginExitoso;
    }

    public LiveData<Boolean> getIngresoInvitado() {
        return mIngresoInvitado;
    }

    public void login(String email, String password) {
        if (email == null || email.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            mError.setValue("Por favor, completa todos los campos");
            return;
        }

        LoginRequest loginRequest = new LoginRequest(email.trim(), password.trim());

        ApiClient.getApiIglesiaGo().login(loginRequest).enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    LoginResponse loginResponse = response.body();
                    String token = loginResponse.getToken();

                    ApiClient.guardarToken(getApplication(), token);

                    int usuarioId = ApiClient.extraerUsuarioIdDesdeToken(token);
                    if (usuarioId <= 0) {
                        usuarioId = obtenerIdDesdeLoginResponse(loginResponse);
                    }
                    ApiClient.guardarUsuarioId(getApplication(), usuarioId);
                    Log.d(TAG, "Login OK - usuarioId guardado: " + usuarioId);

                    setModoInvitado(false);
                    mLoginExitoso.setValue(true);
                    Toast.makeText(getApplication(), "¡Bienvenido!", Toast.LENGTH_SHORT).show();
                } else {
                    mError.setValue("Email o contraseña incorrectos");
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                mError.setValue("Error de conexión: " + t.getMessage());
            }
        });
    }

    public void ingresarComoInvitado() {
        ApiClient.guardarToken(getApplication(), null);
        ApiClient.guardarUsuarioId(getApplication(), 0);
        setModoInvitado(true);
        mIngresoInvitado.setValue(true);
        Toast.makeText(getApplication(), "Ingresaste como invitado", Toast.LENGTH_SHORT).show();
    }

    private int obtenerIdDesdeLoginResponse(LoginResponse loginResponse) {
        if (loginResponse == null) {
            return 0;
        }
        String[] metodos = {"getUsuarioId", "getId", "getUserId"};
        for (String nombreMetodo : metodos) {
            try {
                Method metodo = loginResponse.getClass().getMethod(nombreMetodo);
                Object valor = metodo.invoke(loginResponse);
                if (valor instanceof Number) {
                    int id = ((Number) valor).intValue();
                    if (id > 0) {
                        return id;
                    }
                } else if (valor != null) {
                    int id = Integer.parseInt(String.valueOf(valor).trim());
                    if (id > 0) {
                        return id;
                    }
                }
            } catch (Exception ignored) {
            }
        }
        return 0;
    }

    private void setModoInvitado(boolean esInvitado) {
        SharedPreferences prefs = getApplication().getSharedPreferences("IglesiaGoPrefs", Context.MODE_PRIVATE);
        prefs.edit().putBoolean("modoInvitado", esInvitado).apply();
    }
}