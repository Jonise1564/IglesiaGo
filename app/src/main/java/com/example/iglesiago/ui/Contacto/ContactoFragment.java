package com.example.iglesiago.ui.Contacto;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import com.example.iglesiago.databinding.FragmentContactoBinding;

public class ContactoFragment extends Fragment {

    private FragmentContactoBinding binding;
    private ContactoViewModel mViewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentContactoBinding.inflate(inflater, container, false);
        mViewModel = new ViewModelProvider(this).get(ContactoViewModel.class);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Observar Éxito
        mViewModel.getEnvioExitoso().observe(getViewLifecycleOwner(), exitoso -> {
            if (exitoso) {
                Toast.makeText(getContext(), "¡Consulta enviada!", Toast.LENGTH_SHORT).show();
                Navigation.findNavController(requireView()).popBackStack();
            }
        });

        // Observar Errores
        mViewModel.getError().observe(getViewLifecycleOwner(), error -> {
            if (error != null) {
                Toast.makeText(getContext(), error, Toast.LENGTH_LONG).show();
                binding.btnEnviar.setEnabled(true);
            }
        });

        // Observar Estado de Carga
        mViewModel.getCargando().observe(getViewLifecycleOwner(), cargando -> {
            binding.btnEnviar.setEnabled(!cargando);
            binding.btnEnviar.setText(cargando ? "ENVIANDO..." : "ENVIAR");
        });

        // Evento Click
        binding.btnEnviar.setOnClickListener(v -> {
            String nombre = binding.etNombre.getText().toString().trim();
            String telefono = binding.etTelefono.getText().toString().trim();
            String email = binding.etMail.getText().toString().trim();
            String mensaje = binding.etMensaje.getText().toString().trim();

            mViewModel.enviarConsulta(nombre, telefono, email, mensaje);
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}