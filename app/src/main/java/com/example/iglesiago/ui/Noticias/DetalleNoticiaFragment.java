package com.example.iglesiago.ui.Noticias;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.example.iglesiago.R;
import com.example.iglesiago.databinding.FragmentDetalleNoticiaBinding;

public class DetalleNoticiaFragment extends Fragment {

    private FragmentDetalleNoticiaBinding binding;
    private DetalleNoticiaViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        viewModel = new ViewModelProvider(this).get(DetalleNoticiaViewModel.class);
        binding = FragmentDetalleNoticiaBinding.inflate(inflater, container, false);

        viewModel.getEstado().observe(getViewLifecycleOwner(), estado -> {
            if (estado == null || binding == null || getContext() == null) return;

            binding.tvDetalleNoticiaTitulo.setText(estado.titulo);
            binding.tvDetalleNoticiaContenido.setText(estado.contenido);

            if (estado.imagenUrl != null && !estado.imagenUrl.isEmpty()) {
                Glide.with(this)
                        .load(estado.imagenUrl)
                        .placeholder(R.drawable.ic_launcher_background)
                        .error(android.R.drawable.stat_notify_error)
                        .diskCacheStrategy(DiskCacheStrategy.ALL)
                        .into(binding.imgDetalleNoticia);
            } else {
                Glide.with(this).clear(binding.imgDetalleNoticia);
                binding.imgDetalleNoticia.setImageResource(R.drawable.ic_launcher_background);
            }
        });

        viewModel.cargarDesdeBundle(getArguments());

        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}