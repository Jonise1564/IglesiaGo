package com.example.iglesiago.request;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import org.json.JSONObject;

import java.nio.charset.StandardCharsets;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {

    // public final static String URL_BASE = "http://192.168.88.113:5207/";

    // PARA CASA
    public final static String URL_BASE = "http://192.168.18.14:5207/";

    private static final String PREF_NAME = "token_pref";
    private static final String KEY_TOKEN = "token";
    private static final String KEY_USUARIO_ID = "usuario_id";

    private static IglesiaGoService iglesiaGoService;

    public static IglesiaGoService getApiIglesiaGo() {
        if (iglesiaGoService == null) {
            Gson gson = new GsonBuilder()
                    .setDateFormat("yyyy-MM-dd'T'HH:mm:ss")
                    .setLenient()
                    .create();

            Retrofit retrofit = new Retrofit.Builder()
                    .baseUrl(URL_BASE)
                    .addConverterFactory(GsonConverterFactory.create(gson))
                    .build();

            iglesiaGoService = retrofit.create(IglesiaGoService.class);
        }
        return iglesiaGoService;
    }

    public static void guardarToken(Context context, String token) {
        if (context == null) return;
        SharedPreferences sp = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        if (token == null || token.trim().isEmpty()) {
            sp.edit().remove(KEY_TOKEN).apply();
            return;
        }
        String limpio = token.trim();
        String valorFinal = limpio.startsWith("Bearer ") ? limpio : "Bearer " + limpio;
        sp.edit().putString(KEY_TOKEN, valorFinal).apply();
    }

    public static String leerToken(Context context) {
        if (context == null) return null;
        SharedPreferences sp = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return sp.getString(KEY_TOKEN, null);
    }

    public static void borrarToken(Context context) {
        if (context == null) return;
        SharedPreferences sp = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        sp.edit().clear().apply();
    }

    public static void guardarUsuarioId(Context context, int usuarioId) {
        if (context == null) return;
        SharedPreferences sp = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        if (usuarioId > 0) {
            sp.edit().putInt(KEY_USUARIO_ID, usuarioId).apply();
        } else {
            sp.edit().remove(KEY_USUARIO_ID).apply();
        }
    }

    public static int leerUsuarioId(Context context) {
        if (context == null) return 0;
        SharedPreferences sp = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return sp.getInt(KEY_USUARIO_ID, 0);
    }

    public static int extraerUsuarioIdDesdeToken(String tokenConODinBearer) {
        if (tokenConODinBearer == null || tokenConODinBearer.trim().isEmpty()) {
            return 0;
        }
        try {
            String jwt = tokenConODinBearer.replace("Bearer ", "").trim();
            String[] partes = jwt.split("\\.");
            if (partes.length < 2) {
                return 0;
            }
            byte[] decodedBytes = Base64.decode(
                    partes[1],
                    Base64.URL_SAFE | Base64.NO_WRAP | Base64.NO_PADDING
            );
            String payloadJson = new String(decodedBytes, StandardCharsets.UTF_8);
            JSONObject json = new JSONObject(payloadJson);

            String[] posiblesClaves = {
                    "nameid",
                    "http://schemas.xmlsoap.org/ws/2005/05/identity/claims/nameidentifier",
                    "sub",
                    "usuarioId",
                    "UsuarioId",
                    "id",
                    "Id"
            };

            for (String clave : posiblesClaves) {
                if (json.has(clave)) {
                    Object valor = json.get(clave);
                    if (valor instanceof Number) {
                        int id = ((Number) valor).intValue();
                        if (id > 0) return id;
                    } else if (valor != null) {
                        try {
                            int id = Integer.parseInt(String.valueOf(valor).trim());
                            if (id > 0) return id;
                        } catch (NumberFormatException ignored) {
                        }
                    }
                }
            }
        } catch (Exception ignored) {
        }
        return 0;
    }
}
