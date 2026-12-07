////package com.example.iglesiago.ui.Inicio;
////
////import androidx.lifecycle.LiveData;
////import androidx.lifecycle.MutableLiveData;
////import androidx.lifecycle.ViewModel;
////import com.example.iglesiago.model.Noticia;
////import com.example.iglesiago.request.ApiClient;
////import java.util.List;
////import retrofit2.Call;
////import retrofit2.Callback;
////import retrofit2.Response;
////
////public class InicioViewModel extends ViewModel {
////
////    private MutableLiveData<List<Noticia>> mLista;
////
////    public InicioViewModel() {
////        mLista = new MutableLiveData<>();
////    }
////
////    public LiveData<List<Noticia>> getListaNoticias() {
////        return mLista;
////    }
////
////    public void cargarNoticias() {
////        ApiClient.getApiIglesiaGo().obtenerNoticias().enqueue(new Callback<List<Noticia>>() {
////            @Override
////            public void onResponse(Call<List<Noticia>> call, Response<List<Noticia>> response) {
////                if (response.isSuccessful()) {
////                    mLista.setValue(response.body());
////                }
////            }
////
////            @Override
////            public void onFailure(Call<List<Noticia>> call, Throwable t) {
////                // Manejar error de conexión aquí
////            }
////        });
////    }
////}
//
//
////FUNCIONA PERO SOLO TRAE 5 Y NO TRAE MAS
//
//
////
////package com.example.iglesiago.ui.Inicio;
////
////import androidx.lifecycle.LiveData;
////import androidx.lifecycle.MutableLiveData;
////import androidx.lifecycle.ViewModel;
////
////import com.example.iglesiago.model.Noticia;
////import com.example.iglesiago.request.ApiClient;
////
////import java.util.ArrayList;
////import java.util.List;
////
////import retrofit2.Call;
////import retrofit2.Callback;
////import retrofit2.Response;
////
////public class InicioViewModel extends ViewModel {
////
////    private static final int LIMITE_DEFECTO = 5;
////    private final MutableLiveData<List<Noticia>> mLista = new MutableLiveData<>();
////
////    public LiveData<List<Noticia>> getListaNoticias() {
////        return mLista;
////    }
////
////    public void cargarNoticias() {
////        cargarNoticias(1, LIMITE_DEFECTO);
////    }
////
////    public void cargarNoticias(int pagina, int tamanio) {
////        int page = Math.max(1, pagina);
////        int size = Math.max(1, tamanio);
////
////        ApiClient.getApiIglesiaGo().obtenerNoticias().enqueue(new Callback<List<Noticia>>() {
////            @Override
////            public void onResponse(Call<List<Noticia>> call, Response<List<Noticia>> response) {
////                if (response.isSuccessful() && response.body() != null) {
////                    List<Noticia> todas = response.body();
////                    int desde = (page - 1) * size;
////
////                    if (desde >= todas.size()) {
////                        mLista.setValue(new ArrayList<>());
////                        return;
////                    }
////
////                    int hasta = Math.min(desde + size, todas.size());
////                    mLista.setValue(new ArrayList<>(todas.subList(desde, hasta)));
////                } else {
////                    mLista.setValue(new ArrayList<>());
////                }
////            }
////
////            @Override
////            public void onFailure(Call<List<Noticia>> call, Throwable t) {
////                mLista.setValue(new ArrayList<>());
////            }
////        });
////    }
////}
//
//
//
//
//
//
//
//
//
//package com.example.iglesiago.ui.Noticias;
//
//import androidx.lifecycle.LiveData;
//import androidx.lifecycle.MutableLiveData;
//import androidx.lifecycle.ViewModel;
//
//import com.example.iglesiago.model.Noticia;
//import com.example.iglesiago.request.ApiClient;
//
//import java.util.ArrayList;
//import java.util.List;
//
//import retrofit2.Call;
//import retrofit2.Callback;
//import retrofit2.Response;
//
//public class InicioViewModel extends ViewModel {
//
//    private static final int TAMANIO_PAGINA = 5;
//
//    private final MutableLiveData<List<Noticia>> mLista = new MutableLiveData<>(new ArrayList<>());
//    private final List<Noticia> cacheTotal = new ArrayList<>();
//    private final List<Noticia> acumuladas = new ArrayList<>();
//
//    private int paginaActual = 0;
//    private boolean cargando = false;
//    private boolean hayMasResultados = true;
//
//    public LiveData<List<Noticia>> getListaNoticias() {
//        return mLista;
//    }
//
//    public void cargarInicial() {
//        paginaActual = 0;
//        hayMasResultados = true;
//        acumuladas.clear();
//        cacheTotal.clear();
//        cargarSiguientePagina();
//    }
//
//    public void cargarSiguientePagina() {
//        if (cargando || !hayMasResultados) return;
//        cargando = true;
//
//        if (!cacheTotal.isEmpty()) {
//            entregarSiguienteBloque();
//            cargando = false;
//            return;
//        }
//
//        ApiClient.getApiIglesiaGo().obtenerNoticias().enqueue(new Callback<List<Noticia>>() {
//            @Override
//            public void onResponse(Call<List<Noticia>> call, Response<List<Noticia>> response) {
//                if (response.isSuccessful() && response.body() != null) {
//                    cacheTotal.clear();
//                    cacheTotal.addAll(response.body());
//                    entregarSiguienteBloque();
//                } else {
//                    hayMasResultados = false;
//                }
//                cargando = false;
//            }
//
//            @Override
//            public void onFailure(Call<List<Noticia>> call, Throwable t) {
//                cargando = false;
//            }
//        });
//    }
//
//    private void entregarSiguienteBloque() {
//        int desde = paginaActual * TAMANIO_PAGINA;
//
//        if (desde >= cacheTotal.size()) {
//            hayMasResultados = false;
//            return;
//        }
//
//        int hasta = Math.min(desde + TAMANIO_PAGINA, cacheTotal.size());
//        acumuladas.addAll(cacheTotal.subList(desde, hasta));
//        paginaActual++;
//
//        if (hasta >= cacheTotal.size()) {
//            hayMasResultados = false;
//        }
//
//        mLista.setValue(new ArrayList<>(acumuladas));
//    }
//}





package com.example.iglesiago.ui.Noticias;

import android.os.Bundle;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.iglesiago.model.Noticia;
import com.example.iglesiago.model.NoticiaRepository;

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
}