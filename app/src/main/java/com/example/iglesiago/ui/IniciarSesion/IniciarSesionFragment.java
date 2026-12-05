//package com.example.iglesiago.ui.IniciarSesion;
//
//import android.os.Bundle;
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//import android.widget.Toast;
//
//import androidx.annotation.NonNull;
//import androidx.annotation.Nullable;
//import androidx.fragment.app.Fragment;
//import androidx.lifecycle.ViewModelProvider;
//import androidx.navigation.Navigation;
//
//import com.example.iglesiago.R;
//import com.example.iglesiago.databinding.FragmentIniciarSesionBinding;
//
//public class IniciarSesionFragment extends Fragment {
//
//    private FragmentIniciarSesionBinding binding;
//    private IniciarSesionViewModel iniciarSesionViewModel;
//
//    @Override
//    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
//        binding = FragmentIniciarSesionBinding.inflate(inflater, container, false);
//        iniciarSesionViewModel = new ViewModelProvider(this).get(IniciarSesionViewModel.class);
//        return binding.getRoot();
//    }
//
//    @Override
//    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
//        super.onViewCreated(view, savedInstanceState);
//
//        // 1. Configuración de Observadores (Escuchamos al ViewModel)
//        setupObservers();
//
//        // 2. Evento de clic para Login
//        binding.btnLogin.setOnClickListener(v -> {
//            String email = binding.etEmail.getText().toString().trim();
//            String password = binding.etPassword.getText().toString().trim();
//
//            // UI Feedback inmediato
//            binding.pbLoading.setVisibility(View.VISIBLE);
//            binding.btnLogin.setEnabled(false);
//
//            iniciarSesionViewModel.login(email, password);
//        });
//    }
//
//    private void setupObservers() {
//        // Observar Éxito del Login
//        iniciarSesionViewModel.getLoginExitoso().observe(getViewLifecycleOwner(), exitoso -> {
//            if (exitoso != null && exitoso) {
//                binding.pbLoading.setVisibility(View.GONE);
//                Navigation.findNavController(requireView()).navigate(R.id.nav_inicio);
//                // Actualizamos el menú de la Activity (por si hay opciones de Admin)
//                requireActivity().invalidateOptionsMenu();
//            }
//        });
//
//        // Observar Errores
//        iniciarSesionViewModel.getError().observe(getViewLifecycleOwner(), mensaje -> {
//            if (mensaje != null) {
//                binding.pbLoading.setVisibility(View.GONE);
//                binding.btnLogin.setEnabled(true);
//                Toast.makeText(getContext(), mensaje, Toast.LENGTH_LONG).show();
//            }
//        });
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

package com.example.iglesiago.ui.IniciarSesion;

import android.content.Context;
import android.content.SharedPreferences;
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

import com.example.iglesiago.R;
import com.example.iglesiago.databinding.FragmentIniciarSesionBinding;

public class IniciarSesionFragment extends Fragment {

    private FragmentIniciarSesionBinding binding;
    private IniciarSesionViewModel iniciarSesionViewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentIniciarSesionBinding.inflate(inflater, container, false);
        iniciarSesionViewModel = new ViewModelProvider(this).get(IniciarSesionViewModel.class);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 1. Configuración de Observadores (Escuchamos al ViewModel)
        setupObservers();

        // 2. Evento de clic para Login
        binding.btnLogin.setOnClickListener(v -> {
            String email = binding.etEmail.getText().toString().trim();
            String password = binding.etPassword.getText().toString().trim();

            // UI Feedback inmediato
            binding.pbLoading.setVisibility(View.VISIBLE);
            binding.btnLogin.setEnabled(false);
            binding.btnInvitado.setEnabled(false);

            iniciarSesionViewModel.login(email, password);
        });

        // 3. Evento de clic para Continuar como Invitado
        binding.btnInvitado.setOnClickListener(v -> ingresarComoInvitado());
    }

    private void ingresarComoInvitado() {
        if (getContext() != null) {
            // Limpiamos cualquier token previo para asegurar que no quede sesión autenticada
            SharedPreferences prefs = requireContext().getSharedPreferences("IglesiaGoPrefs", Context.MODE_PRIVATE);
            prefs.edit()
                    .remove("token")
                    .putBoolean("modoInvitado", true)
                    .apply();

            Toast.makeText(getContext(), "Ingresaste como invitado", Toast.LENGTH_SHORT).show();
        }

        requireActivity().invalidateOptionsMenu();
        Navigation.findNavController(requireView()).navigate(R.id.nav_inicio);
    }

    private void setupObservers() {
        // Observar Éxito del Login
        iniciarSesionViewModel.getLoginExitoso().observe(getViewLifecycleOwner(), exitoso -> {
            if (exitoso != null && exitoso) {
                if (getContext() != null) {
                    SharedPreferences prefs = requireContext().getSharedPreferences("IglesiaGoPrefs", Context.MODE_PRIVATE);
                    prefs.edit().putBoolean("modoInvitado", false).apply();
                }

                binding.pbLoading.setVisibility(View.GONE);
                Navigation.findNavController(requireView()).navigate(R.id.nav_inicio);
                // Actualizamos el menú de la Activity (por si hay opciones de Admin)
                requireActivity().invalidateOptionsMenu();
            }
        });

        // Observar Errores
        iniciarSesionViewModel.getError().observe(getViewLifecycleOwner(), mensaje -> {
            if (mensaje != null) {
                binding.pbLoading.setVisibility(View.GONE);
                binding.btnLogin.setEnabled(true);
                binding.btnInvitado.setEnabled(true);
                Toast.makeText(getContext(), mensaje, Toast.LENGTH_LONG).show();
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}







