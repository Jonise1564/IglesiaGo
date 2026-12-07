package com.example.iglesiago.ui.Devocional;

import android.os.Bundle;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.iglesiago.model.Ensenanza;
import com.example.iglesiago.model.EnsenanzaRepository;

import java.util.Collections;
import java.util.List;

public class DevocionalViewModel extends ViewModel {

    private final EnsenanzaRepository repository;
    private final MutableLiveData<List<Ensenanza>> mLista;
    private final MutableLiveData<Boolean> mCargando;
    private final MutableLiveData<String> mError;
    private final MutableLiveData<Bundle> mNavegarADetalle;

    public DevocionalViewModel() {
        this.repository = new EnsenanzaRepository();
        this.mLista = new MutableLiveData<>();
        this.mCargando = new MutableLiveData<>(false);
        this.mError = new MutableLiveData<>(null);
        this.mNavegarADetalle = new MutableLiveData<>(null);
    }

    public LiveData<List<Ensenanza>> getListaEnsenanzas() {
        return mLista;
    }

    public LiveData<Boolean> getCargando() {
        return mCargando;
    }

    public LiveData<String> getError() {
        return mError;
    }

    public LiveData<Bundle> getNavegarADetalle() {
        return mNavegarADetalle;
    }

    public void cargarEnsenanzas() {
        if (Boolean.TRUE.equals(mCargando.getValue())) {
            return;
        }

        mCargando.setValue(true);
        mError.setValue(null);

        repository.obtenerEnsenanzas(new EnsenanzaRepository.EnsenanzasCallback() {
            @Override
            public void onSuccess(List<Ensenanza> ensenanzas) {
                mCargando.setValue(false);
                mLista.setValue(ensenanzas != null ? ensenanzas : Collections.emptyList());
            }

            @Override
            public void onError(String mensajeError) {
                mCargando.setValue(false);
                mError.setValue(mensajeError);
                if (mLista.getValue() == null) {
                    mLista.setValue(Collections.emptyList());
                }
            }
        });
    }

    public void seleccionarEnsenanza(Ensenanza ensenanza) {
        if (ensenanza == null) return;

        Bundle args = new Bundle();
        args.putInt("id", ensenanza.getId());
        args.putString("titulo", ensenanza.getTitulo());
        args.putString("contenido", ensenanza.getContenido());
        args.putString("fechaPublicacion", ensenanza.getFechaPublicacion());
        args.putString("videoUrl", ensenanza.getVideoUrl());

        mNavegarADetalle.setValue(args);
    }

    public void limpiarNavegacion() {
        mNavegarADetalle.setValue(null);
    }

    public void limpiarError() {
        mError.setValue(null);
    }
}
