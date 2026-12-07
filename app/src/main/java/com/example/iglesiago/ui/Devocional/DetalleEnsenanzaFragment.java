package com.example.iglesiago.ui.Devocional;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.bumptech.glide.Glide;
import com.example.iglesiago.R;
import com.example.iglesiago.databinding.FragmentDetalleEnsenanzaBinding;

public class DetalleEnsenanzaFragment extends Fragment {

    private FragmentDetalleEnsenanzaBinding binding;
    private DetalleEnsenanzaViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        viewModel = new ViewModelProvider(this).get(DetalleEnsenanzaViewModel.class);
        binding = FragmentDetalleEnsenanzaBinding.inflate(inflater, container, false);

        viewModel.getEstado().observe(getViewLifecycleOwner(), estado -> {
            if (estado == null) return;

            binding.tvDetalleTitulo.setText(estado.titulo);
            binding.tvDetalleContenido.setText(estado.contenido);

//            if (estado.fechaFormateada.isEmpty()) {
//                binding.tvDetalleFecha.setVisibility(View.GONE);
//            } else {
//                binding.tvDetalleFecha.setVisibility(View.VISIBLE);
//                binding.tvDetalleFecha.setText(estado.fechaFormateada);
//            }

            if (estado.urlMiniatura != null && getContext() != null) {
                Glide.with(getContext())
                        .load(estado.urlMiniatura)
                        .placeholder(R.drawable.ic_launcher_background)
                        .error(R.drawable.ic_launcher_background)
                        .into(binding.imgDetalleVideo);
            }

            if (estado.tieneVideo()) {
                binding.btnVerVideoDetalle.setVisibility(View.VISIBLE);
                binding.btnPlayOverlay.setVisibility(View.VISIBLE);

                View.OnClickListener abrirVideo = v -> {
                    Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(estado.urlVideo));
                    startActivity(intent);
                };

                binding.btnVerVideoDetalle.setOnClickListener(abrirVideo);
                binding.imgDetalleVideo.setOnClickListener(abrirVideo);
                binding.btnPlayOverlay.setOnClickListener(abrirVideo);
            } else {
                binding.btnVerVideoDetalle.setVisibility(View.GONE);
                binding.btnPlayOverlay.setVisibility(View.GONE);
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