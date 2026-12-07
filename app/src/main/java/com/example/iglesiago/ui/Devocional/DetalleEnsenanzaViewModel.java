package com.example.iglesiago.ui.Devocional;

import android.os.Bundle;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class DetalleEnsenanzaViewModel extends ViewModel {

    public static class DetalleUiState {
        public final String titulo;
        public final String fechaFormateada;
        public final String contenido;
        public final String urlVideo;
        public final String urlMiniatura;

        public DetalleUiState(String titulo, String fechaFormateada, String contenido, String urlVideo, String urlMiniatura) {
            this.titulo = titulo;
            this.fechaFormateada = fechaFormateada;
            this.contenido = contenido;
            this.urlVideo = urlVideo;
            this.urlMiniatura = urlMiniatura;
        }

        public boolean tieneVideo() {
            return urlVideo != null && !urlVideo.isEmpty();
        }
    }

    private final MutableLiveData<DetalleUiState> mEstado = new MutableLiveData<>();

    public LiveData<DetalleUiState> getEstado() {
        return mEstado;
    }

    public void cargarDesdeBundle(Bundle args) {
        if (args == null) return;

        String tituloRaw = args.getString("titulo", "");
        String contenidoRaw = args.getString("contenido", "");
        String fechaRaw = args.getString("fechaPublicacion", "");
        String videoRaw = args.getString("videoUrl", "");

        String titulo = !tituloRaw.trim().isEmpty() ? tituloRaw.trim() : "Enseñanza";
        String contenido = contenidoRaw.trim();
        String fecha = !fechaRaw.trim().isEmpty() ? "Publicado: " + formatearFecha(fechaRaw.trim()) : "";

        String urlVideoNormalizada = !videoRaw.trim().isEmpty() ? normalizarUrlVideo(videoRaw.trim()) : null;
        String videoId = extraerVideoId(videoRaw.trim());
        String urlMiniatura = (videoId != null && !videoId.isEmpty())
                ? "https://img.youtube.com/vi/" + videoId + "/0.jpg"
                : null;

        mEstado.setValue(new DetalleUiState(titulo, fecha, contenido, urlVideoNormalizada, urlMiniatura));
    }

    private String formatearFecha(String fechaIso) {
        if (fechaIso.contains("T")) {
            return fechaIso.split("T")[0];
        }
        return fechaIso;
    }

    private String normalizarUrlVideo(String url) {
        String videoId = extraerVideoId(url);
        if (videoId != null && !videoId.isEmpty()) {
            return "https://www.youtube.com/watch?v=" + videoId;
        }
        return url;
    }

    private String extraerVideoId(String url) {
        if (url.contains("embed/")) {
            String[] parts = url.split("embed/");
            if (parts.length > 1) return parts[1].split("[?&]")[0];
        } else if (url.contains("v=")) {
            String[] parts = url.split("v=");
            if (parts.length > 1) return parts[1].split("&")[0];
        } else if (url.contains("youtu.be/")) {
            String[] parts = url.split("youtu.be/");
            if (parts.length > 1) return parts[1].split("[?&]")[0];
        }
        return null;
    }
}