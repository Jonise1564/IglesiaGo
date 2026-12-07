//package com.example.iglesiago.ui.Noticias;
//
//import android.os.Bundle;
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//
//import androidx.annotation.NonNull;
//import androidx.fragment.app.Fragment;
//import androidx.lifecycle.ViewModelProvider;
//import androidx.recyclerview.widget.LinearLayoutManager;
//import androidx.recyclerview.widget.RecyclerView;
//
//import com.example.iglesiago.databinding.FragmentInicioBinding;
//
//import java.util.ArrayList;
//
//public class InicioFragment extends Fragment {
//
//    private FragmentInicioBinding binding;
//    private InicioViewModel inicioViewModel;
//    private NoticiaAdapter adapter;
//
//    @Override
//    public View onCreateView(@NonNull LayoutInflater inflater,
//                             ViewGroup container, Bundle savedInstanceState) {
//
//        inicioViewModel = new ViewModelProvider(this).get(InicioViewModel.class);
//
//        binding = FragmentInicioBinding.inflate(inflater, container, false);
//        View root = binding.getRoot();
//
//        // 1. Configurar RecyclerView y Adapter
//        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext());
//        binding.rvNoticias.setLayoutManager(layoutManager);
//        adapter = new NoticiaAdapter(new ArrayList<>(), getContext());
//        binding.rvNoticias.setAdapter(adapter);
//
//        // 2. Detectar scroll al final para traer los siguientes 5 resultados
//        binding.rvNoticias.addOnScrollListener(new RecyclerView.OnScrollListener() {
//            @Override
//            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
//                super.onScrolled(recyclerView, dx, dy);
//                if (dy <= 0) return;
//
//                int totalItems = layoutManager.getItemCount();
//                int ultimoVisible = layoutManager.findLastVisibleItemPosition();
//
//                if (totalItems > 0 && ultimoVisible >= totalItems - 1) {
//                    inicioViewModel.cargarSiguientePagina();
//                }
//            }
//        });
//
//        // 3. Observar los cambios en la lista acumulada
//        inicioViewModel.getListaNoticias().observe(getViewLifecycleOwner(), noticias -> {
//            if (noticias != null && adapter != null) {
//                adapter.actualizarLista(noticias);
//            }
//        });
//
//        // 4. Carga inicial (primeros 5)
//        if (savedInstanceState == null) {
//            inicioViewModel.cargarInicial();
//        }
//
//        return root;
//    }
//
//    @Override
//    public void onDestroyView() {
//        super.onDestroyView();
//        binding = null;
//    }
//}
//
//


package com.example.iglesiago.ui.Noticias;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.iglesiago.R;
import com.example.iglesiago.databinding.FragmentInicioBinding;

import java.util.ArrayList;

public class InicioFragment extends Fragment {

    private FragmentInicioBinding binding;
    private InicioViewModel inicioViewModel;
    private NoticiaAdapter adapter;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        inicioViewModel = new ViewModelProvider(this).get(InicioViewModel.class);

        binding = FragmentInicioBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext());
        binding.rvNoticias.setLayoutManager(layoutManager);
        adapter = new NoticiaAdapter(
                new ArrayList<>(),
                getContext(),
                inicioViewModel::seleccionarNoticia
        );
        binding.rvNoticias.setAdapter(adapter);

        binding.rvNoticias.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                if (dy <= 0) return;

                int totalItems = layoutManager.getItemCount();
                int ultimoVisible = layoutManager.findLastVisibleItemPosition();

                if (totalItems > 0 && ultimoVisible >= totalItems - 1) {
                    inicioViewModel.cargarSiguientePagina();
                }
            }
        });

        inicioViewModel.getListaNoticias().observe(getViewLifecycleOwner(), noticias -> {
            if (noticias != null && adapter != null) {
                adapter.actualizarLista(noticias);
            }
        });

        inicioViewModel.getNavegarADetalle().observe(getViewLifecycleOwner(), args -> {
            if (args != null) {
                abrirFragmentDetalle(args);
                inicioViewModel.limpiarNavegacion();
            }
        });

        inicioViewModel.getError().observe(getViewLifecycleOwner(), error -> {
            if (error != null && getContext() != null) {
                Toast.makeText(getContext(), error, Toast.LENGTH_SHORT).show();
                inicioViewModel.limpiarError();
            }
        });

        if (savedInstanceState == null) {
            inicioViewModel.cargarInicial();
        }

        return root;
    }

    private void abrirFragmentDetalle(Bundle args) {
        try {
            Navigation.findNavController(requireView())
                    .navigate(R.id.action_nav_inicio_to_detalleNoticiaFragment, args);
        } catch (Exception e) {
            DetalleNoticiaFragment fragment = new DetalleNoticiaFragment();
            fragment.setArguments(args);

            View parent = (View) requireView().getParent();
            int containerId = parent != null ? parent.getId() : android.R.id.content;

            requireActivity().getSupportFragmentManager()
                    .beginTransaction()
                    .replace(containerId, fragment)
                    .addToBackStack(null)
                    .commit();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}