//package com.example.iglesiago.request;
//
//import com.example.iglesiago.model.Consulta;
//import com.example.iglesiago.model.MensajeConsulta;
//import com.example.iglesiago.model.Ensenanza;
//import com.example.iglesiago.model.LoginResponse;
//import com.example.iglesiago.model.Noticia;
//import com.example.iglesiago.model.Usuario;
//
//import java.util.List;
//import okhttp3.ResponseBody;
//import retrofit2.Call;
//import retrofit2.http.*;
//
//public interface IglesiaGoService {
//
//    // --- AUTENTICACIÓN ---
//    @POST("Auth/Login")
//    Call<LoginResponse> login(@Body LoginRequest loginRequest);
//
//    @GET("api/Usuarios/perfil")
//    Call<Usuario> obtenerPerfil(@Header("Authorization") String token);
//
//    // --- NOTICIAS Y ENSEÑANZAS ---
//    @GET("api/NoticiasApi")
//    Call<List<Noticia>> obtenerNoticias();
//
//    @GET("api/EnsenanzasApi")
//    Call<List<Ensenanza>> obtenerEnsenanzas();
//
//    // --- GESTIÓN DE CONSULTAS ---
//
//    // A. Enviar una consulta nueva (Desde ContactoFragment)
//    @POST("api/ConsultasApi")
//    //Call<ResponseBody> enviarConsulta(@Header("Authorization") String token, @Body Consulta consulta);
//   // Call<ResponseBody> enviarConsulta(@Header("Authorization")  @Body Consulta consulta);
//    Call<ResponseBody> enviarConsulta(@Body Consulta consulta);
//
//    // B. Obtener todas las consultas (Lista principal para Admin)
//    @GET("api/ConsultasApi")
//    Call<List<Consulta>> getConsultas(@Header("Authorization") String token);
//
//    // C. Obtener una consulta específica con su hilo
//    @GET("api/ConsultasApi/{id}")
//    Call<Consulta> getConsultaDetalle(@Header("Authorization") String token, @Path("id") int id);
//
//    // D. Enviar una respuesta nueva al hilo
//    @POST("api/ConsultasApi/Responder")
//    Call<ResponseBody> responderConsulta(@Header("Authorization") String token, @Body MensajeConsulta nuevoMensaje);
//
//    // E. Eliminar una consulta
//    @DELETE("api/ConsultasApi/{id}")
//    Call<Void> deleteConsulta(@Header("Authorization") String token, @Path("id") int id);
//
//    // --- GESTIÓN DE PERFIL ---
//    @PUT("api/Usuarios/actualizar")
//    Call<Usuario> actualizarPerfil(@Header("Authorization") String token, @Body Usuario usuario);
//}







package com.example.iglesiago.request;

import com.example.iglesiago.model.CambiarPasswordPerfilDto;
import com.example.iglesiago.model.Consulta;
import com.example.iglesiago.model.Ensenanza;
import com.example.iglesiago.model.LoginResponse;
import com.example.iglesiago.model.MensajeConsulta;
import com.example.iglesiago.model.Noticia;
import com.example.iglesiago.model.Usuario;
import com.example.iglesiago.ui.Perfil.PerfilUsuario;

import java.util.List;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Part;
import retrofit2.http.Path;

public interface IglesiaGoService {

    // --- AUTENTICACIÓN ---
    @POST("Auth/Login")
    Call<LoginResponse> login(@Body LoginRequest loginRequest);

    // --- NOTICIAS Y ENSEÑANZAS ---
    @GET("api/NoticiasApi")
    Call<List<Noticia>> obtenerNoticias();

    @GET("api/EnsenanzasApi")
    Call<List<Ensenanza>> obtenerEnsenanzas();

    // --- GESTIÓN DE CONSULTAS ---

    // A. Enviar una consulta nueva (Desde ContactoFragment)
    @POST("api/ConsultasApi")
    Call<ResponseBody> enviarConsulta(@Body Consulta consulta);

    // B. Obtener todas las consultas (Lista principal para Admin)
    @GET("api/ConsultasApi")
    Call<List<Consulta>> getConsultas(@Header("Authorization") String token);

    // C. Obtener una consulta específica con su hilo
    @GET("api/ConsultasApi/{id}")
    Call<Consulta> getConsultaDetalle(@Header("Authorization") String token, @Path("id") int id);

    // D. Enviar una respuesta nueva al hilo
    @POST("api/ConsultasApi/Responder")
    Call<ResponseBody> responderConsulta(@Header("Authorization") String token, @Body MensajeConsulta nuevoMensaje);

    // E. Eliminar una consulta
    @DELETE("api/ConsultasApi/{id}")
    Call<Void> deleteConsulta(@Header("Authorization") String token, @Path("id") int id);

    // --- GESTIÓN DE PERFIL ---
        @GET("api/Usuarios/perfil")
        Call<Usuario> obtenerPerfil(@Header("Authorization") String token);

        @PUT("api/Usuarios/actualizar")
        Call<Usuario> actualizarPerfil(@Header("Authorization") String token, @Body Usuario usuario);

        // --- GESTIÓN DE PERFIL (PersonasController -> api/personas) ---
        @GET("api/personas/usuario/{usuarioId}")
        Call<PerfilUsuario> obtenerPerfilPorUsuario(
                @Header("Authorization") String token,
                @Path("usuarioId") int usuarioId
        );

        @PUT("api/personas/usuario/{usuarioId}")
        Call<Void> actualizarPerfilPorUsuario(
                @Header("Authorization") String token,
                @Path("usuarioId") int usuarioId,
                @Body PerfilUsuario perfil
        );

    @PUT("api/personas/usuario/{usuarioId}/password")
    Call<ResponseBody> cambiarPasswordPerfil(
            @Header("Authorization") String token,
            @Path("usuarioId") int usuarioId,
            @Body CambiarPasswordPerfilDto dto
    );

    @Multipart
    @POST("api/noticiasapi")
    Call<Noticia> crearNoticia(
            @Header("Authorization") String authorization,
            @Part("Cuerpo") RequestBody cuerpo,
            @Part("Fecha") RequestBody fecha,
            @Part("ImagenPortada") RequestBody imagenPortada,
            @Part MultipartBody.Part imagen
    );
}
