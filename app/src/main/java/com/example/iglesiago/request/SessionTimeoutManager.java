package com.example.iglesiago.request;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;

public class SessionTimeoutManager {

    public static final long TIMEOUT_MS = 2 * 60 * 1000L; // 2 minutos

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable timeoutRunnable;
    private boolean activo = false;

    public SessionTimeoutManager(Runnable onTimeout) {
        this.timeoutRunnable = onTimeout;
    }

    public void iniciar() {
        activo = true;
        reiniciar();
    }

    public void reiniciar() {
        handler.removeCallbacks(timeoutRunnable);
        if (activo) {
            handler.postDelayed(timeoutRunnable, TIMEOUT_MS);
        }
    }

    public void detener() {
        activo = false;
        handler.removeCallbacks(timeoutRunnable);
    }

    public static void limpiarSesion(Context context) {
        if (context == null) return;
        ApiClient.borrarToken(context);
        SharedPreferences prefs = context.getSharedPreferences("IglesiaGoPrefs", Context.MODE_PRIVATE);
        prefs.edit()
                .remove("token")
                .putBoolean("modoInvitado", false)
                .apply();
    }
}