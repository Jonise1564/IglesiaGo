package com.example.iglesiago.ui.Noticias;

import android.os.Bundle;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class DetalleNoticiaViewModel extends ViewModel {

    public static class DetalleNoticiaUiState {
        public final String titulo;
        public final String contenido;
        public final String imagenUrl;

        public DetalleNoticiaUiState(String titulo, String contenido, String imagenUrl) {
            this.titulo = titulo;
            this.contenido = contenido;
            this.imagenUrl = imagenUrl;
        }
    }

    private final MutableLiveData<DetalleNoticiaUiState> mEstado = new MutableLiveData<>();

    public LiveData<DetalleNoticiaUiState> getEstado() {
        return mEstado;
    }

    public void cargarDesdeBundle(Bundle args) {
        if (args == null) return;

        String tituloRaw = args.getString("titulo", "");
        String contenidoRaw = args.getString("contenido", "");
        String imagenRaw = args.getString("imagenUrl", "");

        String titulo = !tituloRaw.trim().isEmpty() ? tituloRaw.trim() : "Noticia";
        String contenido = contenidoRaw.trim();
        String imagenUrl = !imagenRaw.trim().isEmpty() ? imagenRaw.trim() : null;

        mEstado.setValue(new DetalleNoticiaUiState(titulo, contenido, imagenUrl));
    }
}