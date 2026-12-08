package com.example.iglesiago.ui.Noticias;

import android.content.Context;
import android.os.Bundle;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.iglesiago.model.Noticia;
import com.example.iglesiago.model.NoticiaRepository;
import com.example.iglesiago.request.ApiClient;

import java.util.ArrayList;
import java.util.List;

public class InicioViewModel extends ViewModel {

    private static final int TAMANIO_PAGINA = 5;

    private final NoticiaRepository repository;
    private final MutableLiveData<List<Noticia>> mLista = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<String> mError = new MutableLiveData<>(null);
    private final MutableLiveData<Bundle> mNavegarADetalle = new MutableLiveData<>(null);

    private final List<Noticia> cacheTotal = new ArrayList<>();
    private final List<Noticia> acumuladas = new ArrayList<>();

    private int paginaActual = 0;
    private boolean cargando = false;
    private boolean hayMasResultados = true;

    public InicioViewModel() {
        this.repository = new NoticiaRepository();
    }

    public LiveData<List<Noticia>> getListaNoticias() {
        return mLista;
    }

    public LiveData<String> getError() {
        return mError;
    }

    public LiveData<Bundle> getNavegarADetalle() {
        return mNavegarADetalle;
    }

    public void cargarInicial() {
        paginaActual = 0;
        hayMasResultados = true;
        acumuladas.clear();
        cacheTotal.clear();
        cargarSiguientePagina();
    }

    public void cargarSiguientePagina() {
        if (cargando || !hayMasResultados) return;
        cargando = true;
        mError.setValue(null);

        if (!cacheTotal.isEmpty()) {
            entregarSiguienteBloque();
            cargando = false;
            return;
        }

        repository.obtenerNoticias(new NoticiaRepository.NoticiasCallback() {
            @Override
            public void onSuccess(List<Noticia> noticias) {
                cacheTotal.clear();
                if (noticias != null) {
                    cacheTotal.addAll(noticias);
                }
                entregarSiguienteBloque();
                cargando = false;
            }

            @Override
            public void onError(String mensajeError) {
                mError.setValue(mensajeError);
                cargando = false;
            }
        });
    }

    public void seleccionarNoticia(Noticia noticia) {
        if (noticia == null) return;

        Bundle args = new Bundle();
        args.putInt("id", noticia.getId());
        args.putString("titulo", noticia.getTitulo());
        args.putString("contenido", noticia.getContenido());
        args.putString("imagenUrl", noticia.getImagenUrl());

        mNavegarADetalle.setValue(args);
    }

    public void limpiarNavegacion() {
        mNavegarADetalle.setValue(null);
    }

    public void limpiarError() {
        mError.setValue(null);
    }

    private void entregarSiguienteBloque() {
        int desde = paginaActual * TAMANIO_PAGINA;

        if (desde >= cacheTotal.size()) {
            hayMasResultados = false;
            return;
        }

        int hasta = Math.min(desde + TAMANIO_PAGINA, cacheTotal.size());
        acumuladas.addAll(cacheTotal.subList(desde, hasta));
        paginaActual++;

        if (hasta >= cacheTotal.size()) {
            hayMasResultados = false;
        }

        mLista.setValue(new ArrayList<>(acumuladas));
    }


    private final MutableLiveData<Boolean> mPuedeCrearNoticia = new MutableLiveData<>(false);

    public LiveData<Boolean> getPuedeCrearNoticia() {
        return mPuedeCrearNoticia;
    }

    public void actualizarPermisoCreacion(Context context) {
        String token = ApiClient.leerToken(context);
        boolean logueado = token != null && !token.trim().isEmpty();
        mPuedeCrearNoticia.setValue(logueado);
    }

}