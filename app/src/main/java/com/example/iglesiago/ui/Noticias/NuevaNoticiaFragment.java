package com.example.iglesiago.ui.Noticias;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import com.bumptech.glide.Glide;
import com.example.iglesiago.R;

public class NuevaNoticiaFragment extends Fragment {

    private NuevaNoticiaViewModel viewModel;
    private EditText etCuerpoNoticia;
    private ImageView imgPreviewNoticia;
    private Button btnSeleccionarImagen;
    private Button btnGuardarNoticia;
    private ProgressBar progressBar;

    private final ActivityResultLauncher<String> selectorImagenLauncher =
            registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    viewModel.seleccionarImagen(uri);
                }
            });

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        View root = inflater.inflate(R.layout.fragment_nueva_noticia, container, false);
        viewModel = new ViewModelProvider(this).get(NuevaNoticiaViewModel.class);

        etCuerpoNoticia = root.findViewById(R.id.etCuerpoNoticia);
        imgPreviewNoticia = root.findViewById(R.id.imgPreviewNoticia);
        btnSeleccionarImagen = root.findViewById(R.id.btnSeleccionarImagen);
        btnGuardarNoticia = root.findViewById(R.id.btnGuardarNoticia);
        progressBar = root.findViewById(R.id.progressBar);

        btnSeleccionarImagen.setOnClickListener(v -> selectorImagenLauncher.launch("image/*"));

        btnGuardarNoticia.setOnClickListener(v -> {
            String cuerpo = etCuerpoNoticia.getText() != null ? etCuerpoNoticia.getText().toString() : "";
            viewModel.crearNoticia(getContext(), cuerpo);
        });

        viewModel.getImagenUri().observe(getViewLifecycleOwner(), uri -> {
            if (uri != null && getContext() != null) {
                Glide.with(this).load(uri).into(imgPreviewNoticia);
            } else {
                imgPreviewNoticia.setImageResource(R.drawable.ic_launcher_background);
            }
        });

        viewModel.getGuardando().observe(getViewLifecycleOwner(), guardando -> {
            boolean activo = Boolean.TRUE.equals(guardando);
            if (progressBar != null) {
                progressBar.setVisibility(activo ? View.VISIBLE : View.GONE);
            }
            btnGuardarNoticia.setEnabled(!activo);
            btnSeleccionarImagen.setEnabled(!activo);
        });

        viewModel.getError().observe(getViewLifecycleOwner(), error -> {
            if (error != null && getContext() != null) {
                Toast.makeText(getContext(), error, Toast.LENGTH_LONG).show();
                viewModel.limpiarError();
            }
        });

        viewModel.getNoticiaCreada().observe(getViewLifecycleOwner(), creada -> {
            if (creada != null && getContext() != null) {
                Toast.makeText(getContext(), "Noticia publicada correctamente", Toast.LENGTH_SHORT).show();
                try {
                    Navigation.findNavController(requireView()).popBackStack();
                } catch (Exception ignored) {
                    requireActivity().getSupportFragmentManager().popBackStack();
                }
            }
        });

        return root;
    }
}