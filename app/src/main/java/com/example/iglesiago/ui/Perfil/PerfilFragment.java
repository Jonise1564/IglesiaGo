//package com.example.iglesiago.ui.Perfil;
//
//import android.app.DatePickerDialog;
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
//
//import com.example.iglesiago.databinding.FragmentPerfilBinding;
//import com.example.iglesiago.request.ApiClient;
//import com.google.android.material.textfield.TextInputEditText;
//
//import java.util.Arrays;
//import java.util.Calendar;
//import java.util.List;
//import java.util.Locale;
//
//public class PerfilFragment extends Fragment {
//
//    private FragmentPerfilBinding binding;
//    private PerfilViewModel perfilViewModel;
//    private boolean modoEdicion = false;
//    private List<TextInputEditText> camposPerfilEditables;
//
//    @Override
//    public View onCreateView(@NonNull LayoutInflater inflater,
//                             ViewGroup container, Bundle savedInstanceState) {
//        perfilViewModel = new ViewModelProvider(this).get(PerfilViewModel.class);
//
//        binding = FragmentPerfilBinding.inflate(inflater, container, false);
//        View root = binding.getRoot();
//
//        camposPerfilEditables = Arrays.asList(
//                binding.etNombres,
//                binding.etApellidos,
//                binding.etDni,
//                binding.etFechaNacimiento,
//                binding.etCorreo,
//                binding.etTelefonoPrincipal,
//                binding.etTelefonoAlternativo,
//                binding.etDireccion,
//                binding.etCiudad,
//                binding.etProvincia,
//                binding.etPais
//        );
//
//        establecerModoEdicion(false);
//        configurarEventos();
//
//        return root;
//    }
//
//    @Override
//    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
//        super.onViewCreated(view, savedInstanceState);
//
//        observarViewModel();
//        solicitarPerfilUsuario();
//    }
//
//    private String obtenerBearerToken() {
//        String token = ApiClient.leerToken(requireContext());
//        if (token == null || token.trim().isEmpty()) {
//            return null;
//        }
//        token = token.trim();
//        return token.startsWith("Bearer ") ? token : "Bearer " + token;
//    }
//
//    private void solicitarPerfilUsuario() {
//        String bearerToken = obtenerBearerToken();
//        int usuarioId = ApiClient.leerUsuarioId(requireContext());
//
//        if (bearerToken != null && usuarioId > 0) {
//            perfilViewModel.cargarPerfil(bearerToken, usuarioId);
//        } else {
//            Toast.makeText(requireContext(), "Sesión incompleta (falta token o ID de usuario)", Toast.LENGTH_SHORT).show();
//        }
//    }
//
//    private void establecerModoEdicion(boolean activar) {
//        modoEdicion = activar;
//
//        for (TextInputEditText campo : camposPerfilEditables) {
//            campo.setEnabled(activar);
//            boolean esFecha = campo.getId() == binding.etFechaNacimiento.getId();
//            campo.setFocusable(activar && !esFecha);
//            campo.setFocusableInTouchMode(activar && !esFecha);
//            campo.setClickable(activar);
//        }
//
//        binding.btnGuardarCambios.setVisibility(activar ? View.VISIBLE : View.GONE);
//        binding.editProfileButton.setText(activar ? "CANCELAR EDICIÓN" : "EDITAR PERFIL");
//
//        if (activar) {
//            binding.etNombres.requestFocus();
//        }
//    }
//
//    private void configurarEventos() {
//        binding.editProfileButton.setOnClickListener(v -> {
//            if (!modoEdicion) {
//                establecerModoEdicion(true);
//            } else {
//                establecerModoEdicion(false);
//                solicitarPerfilUsuario();
//                Toast.makeText(getContext(), "Edición cancelada", Toast.LENGTH_SHORT).show();
//            }
//        });
//
//        binding.etFechaNacimiento.setOnClickListener(v -> {
//            if (!modoEdicion) return;
//            mostrarSelectorFecha();
//        });
//
//        binding.btnGuardarCambios.setOnClickListener(v -> {
//            String bearerToken = obtenerBearerToken();
//            int usuarioId = ApiClient.leerUsuarioId(requireContext());
//
//            if (bearerToken == null || usuarioId <= 0) {
//                Toast.makeText(getContext(), "Sesión no iniciada", Toast.LENGTH_SHORT).show();
//                return;
//            }
//
//            com.example.iglesiago.ui.Perfil.PerfilUsuario editado = construirPerfilDesdeCampos(perfilViewModel.getPerfil().getValue(), usuarioId);
//            perfilViewModel.actualizarPerfil(bearerToken, usuarioId, editado);
//            establecerModoEdicion(false);
//        });
//
//        binding.btnActualizarPassword.setOnClickListener(v -> {
//            String bearerToken = obtenerBearerToken();
//            int usuarioId = ApiClient.leerUsuarioId(requireContext());
//
//            if (bearerToken == null || usuarioId <= 0) {
//                Toast.makeText(getContext(), "Sesión no iniciada", Toast.LENGTH_SHORT).show();
//                return;
//            }
//
//            String actual = texto(binding.etPasswordActual);
//            String nueva = texto(binding.etPasswordNueva);
//            String confirmar = texto(binding.etPasswordConfirmar);
//
//            if (actual.isEmpty() || nueva.isEmpty() || confirmar.isEmpty()) {
//                Toast.makeText(getContext(), "Completá todos los campos de contraseña", Toast.LENGTH_SHORT).show();
//                return;
//            }
//            if (nueva.length() < 6) {
//                Toast.makeText(getContext(), "La nueva contraseña debe tener al menos 6 caracteres", Toast.LENGTH_SHORT).show();
//                return;
//            }
//            if (!nueva.equals(confirmar)) {
//                Toast.makeText(getContext(), "La nueva contraseña y la confirmación no coinciden", Toast.LENGTH_SHORT).show();
//                return;
//            }
//
//            perfilViewModel.cambiarPassword(bearerToken, usuarioId, actual, nueva, confirmar);
//        });
//
//        binding.btnCerrarPerfil.setOnClickListener(v -> {
//            if (getActivity() != null) {
//                getActivity().getOnBackPressedDispatcher().onBackPressed();
//            }
//        });
//    }
//
//    private void observarViewModel() {
//        perfilViewModel.getPerfil().observe(getViewLifecycleOwner(), perfil -> {
//            if (perfil == null || binding == null) return;
//
//            String nombres = perfil.getNombres() != null ? perfil.getNombres().trim() : "";
//            String apellidos = perfil.getApellidos() != null ? perfil.getApellidos().trim() : "";
//            String nombreCompleto = (nombres + " " + apellidos).trim();
//            String email = perfil.getEmail() != null ? perfil.getEmail() : "";
//            String rol = perfil.getRol() != null && !perfil.getRol().trim().isEmpty()
//                    ? perfil.getRol().toUpperCase(Locale.getDefault())
//                    : "MIEMBRO";
//
//            binding.userName.setText(nombreCompleto.isEmpty() ? "Usuario" : nombreCompleto);
//            binding.userRoleBadge.setText(rol);
//            binding.userEmail.setText(email);
//
//            binding.etNombres.setText(nombres);
//            binding.etApellidos.setText(apellidos);
//            binding.etDni.setText(perfil.getDocumentoIdentidad());
//            binding.etFechaNacimiento.setText(perfil.getFechaNacimiento());
//            binding.etCorreo.setText(email);
//            binding.etTelefonoPrincipal.setText(perfil.getTelefono());
//            binding.etTelefonoAlternativo.setText(perfil.getTelefonoAlternativo());
//            binding.etDireccion.setText(perfil.getDireccion());
//            binding.etCiudad.setText(perfil.getCiudad());
//            binding.etProvincia.setText(perfil.getEstadoProvincia());
//            binding.etPais.setText(perfil.getPais());
//        });
//
//        perfilViewModel.getPasswordActualizada().observe(getViewLifecycleOwner(), actualizada -> {
//            if (Boolean.TRUE.equals(actualizada) && binding != null) {
//                binding.etPasswordActual.setText("");
//                binding.etPasswordNueva.setText("");
//                binding.etPasswordConfirmar.setText("");
//            }
//        });
//
//        perfilViewModel.getCargando().observe(getViewLifecycleOwner(), cargando -> {
//            if (binding == null || cargando == null) return;
//            binding.editProfileButton.setEnabled(!cargando);
//            binding.btnGuardarCambios.setEnabled(!cargando);
//            binding.btnActualizarPassword.setEnabled(!cargando);
//        });
//
//        perfilViewModel.getMensajeEstado().observe(getViewLifecycleOwner(), mensaje -> {
//            if (mensaje != null && !mensaje.trim().isEmpty()) {
//                Toast.makeText(getContext(), mensaje, Toast.LENGTH_SHORT).show();
//            }
//        });
//    }
//
//    private com.example.iglesiago.ui.Perfil.PerfilUsuario construirPerfilDesdeCampos(com.example.iglesiago.ui.Perfil.PerfilUsuario actual, int usuarioId) {
//        com.example.iglesiago.ui.Perfil.PerfilUsuario editado = new com.example.iglesiago.ui.Perfil.PerfilUsuario();
//        editado.setUsuarioId(usuarioId);
//
//        if (actual != null) {
//            editado.setRol(actual.getRol());
//            editado.setDevocionalesCount(actual.getDevocionalesCount());
//            editado.setDiasActivoCount(actual.getDiasActivoCount());
//        }
//
//        editado.setNombres(texto(binding.etNombres));
//        editado.setApellidos(texto(binding.etApellidos));
//        editado.setDocumentoIdentidad(texto(binding.etDni));
//        editado.setFechaNacimiento(texto(binding.etFechaNacimiento));
//        editado.setEmail(texto(binding.etCorreo));
//        editado.setTelefono(texto(binding.etTelefonoPrincipal));
//        editado.setTelefonoAlternativo(texto(binding.etTelefonoAlternativo));
//        editado.setDireccion(texto(binding.etDireccion));
//        editado.setCiudad(texto(binding.etCiudad));
//        editado.setEstadoProvincia(texto(binding.etProvincia));
//        editado.setPais(texto(binding.etPais));
//
//        return editado;
//    }
//
//    private String texto(TextInputEditText editText) {
//        return editText.getText() != null ? editText.getText().toString().trim() : "";
//    }
//
//    private void mostrarSelectorFecha() {
//        Calendar calendario = Calendar.getInstance();
//        DatePickerDialog dialog = new DatePickerDialog(
//                requireContext(),
//                (view, year, month, dayOfMonth) -> {
//                    String fechaFormateada = String.format(
//                            Locale.getDefault(), "%02d/%02d/%04d", dayOfMonth, month + 1, year
//                    );
//                    binding.etFechaNacimiento.setText(fechaFormateada);
//                },
//                calendario.get(Calendar.YEAR),
//                calendario.get(Calendar.MONTH),
//                calendario.get(Calendar.DAY_OF_MONTH)
//        );
//        dialog.show();
//    }
//
//    @Override
//    public void onDestroyView() {
//        super.onDestroyView();
//        binding = null;
//    }
//}




package com.example.iglesiago.ui.Perfil;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.iglesiago.databinding.FragmentPerfilBinding;
import com.example.iglesiago.request.ApiClient;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class PerfilFragment extends Fragment {

    private FragmentPerfilBinding binding;
    private PerfilViewModel perfilViewModel;
    private boolean modoEdicion = false;
    private List<TextInputEditText> camposPerfilEditables;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        perfilViewModel = new ViewModelProvider(this).get(PerfilViewModel.class);

        binding = FragmentPerfilBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        camposPerfilEditables = Arrays.asList(
                binding.etNombres,
                binding.etApellidos,
                binding.etDni,
                binding.etFechaNacimiento,
                binding.etCorreo,
                binding.etTelefonoPrincipal,
                binding.etTelefonoAlternativo,
                binding.etDireccion,
                binding.etCiudad,
                binding.etProvincia,
                binding.etPais
        );

        establecerModoEdicion(false);
        configurarEventos();

        return root;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        observarViewModel();
        solicitarPerfilUsuario();
    }

    private String obtenerBearerToken() {
        String token = ApiClient.leerToken(requireContext());
        if (token == null || token.trim().isEmpty()) {
            return null;
        }
        token = token.trim();
        return token.startsWith("Bearer ") ? token : "Bearer " + token;
    }

    private void solicitarPerfilUsuario() {
        String bearerToken = obtenerBearerToken();
        int usuarioId = ApiClient.leerUsuarioId(requireContext());

        if (bearerToken != null && usuarioId > 0) {
            perfilViewModel.cargarPerfil(bearerToken, usuarioId);
        } else {
            Toast.makeText(requireContext(), "Sesión incompleta (falta token o ID de usuario)", Toast.LENGTH_SHORT).show();
        }
    }

    private void establecerModoEdicion(boolean activar) {
        modoEdicion = activar;

        for (TextInputEditText campo : camposPerfilEditables) {
            campo.setEnabled(activar);
            boolean esFecha = campo.getId() == binding.etFechaNacimiento.getId();
            campo.setFocusable(activar && !esFecha);
            campo.setFocusableInTouchMode(activar && !esFecha);
            campo.setClickable(activar);
        }

        binding.btnGuardarCambios.setVisibility(activar ? View.VISIBLE : View.GONE);
        binding.editProfileButton.setText(activar ? "CANCELAR EDICIÓN" : "EDITAR PERFIL");

        if (activar) {
            binding.etNombres.requestFocus();
        }
    }

    private void configurarEventos() {
        binding.editProfileButton.setOnClickListener(v -> {
            if (!modoEdicion) {
                establecerModoEdicion(true);
            } else {
                establecerModoEdicion(false);
                solicitarPerfilUsuario();
                Toast.makeText(getContext(), "Edición cancelada", Toast.LENGTH_SHORT).show();
            }
        });

        binding.etFechaNacimiento.setOnClickListener(v -> {
            if (!modoEdicion) return;
            mostrarSelectorFecha();
        });

        binding.btnGuardarCambios.setOnClickListener(v -> {
            String bearerToken = obtenerBearerToken();
            int usuarioId = ApiClient.leerUsuarioId(requireContext());

            if (bearerToken == null || usuarioId <= 0) {
                Toast.makeText(getContext(), "Sesión no iniciada", Toast.LENGTH_SHORT).show();
                return;
            }

            com.example.iglesiago.ui.Perfil.PerfilUsuario editado = construirPerfilDesdeCampos(perfilViewModel.getPerfil().getValue(), usuarioId);
            perfilViewModel.actualizarPerfil(bearerToken, usuarioId, editado);
            establecerModoEdicion(false);
        });

        binding.btnActualizarPassword.setOnClickListener(v -> {
            String bearerToken = obtenerBearerToken();
            int usuarioId = ApiClient.leerUsuarioId(requireContext());

            if (bearerToken == null || usuarioId <= 0) {
                Toast.makeText(getContext(), "Sesión no iniciada", Toast.LENGTH_SHORT).show();
                return;
            }

            String actual = texto(binding.etPasswordActual);
            String nueva = texto(binding.etPasswordNueva);
            String confirmar = texto(binding.etPasswordConfirmar);

            if (actual.isEmpty() || nueva.isEmpty() || confirmar.isEmpty()) {
                Toast.makeText(getContext(), "Completá todos los campos de contraseña", Toast.LENGTH_SHORT).show();
                return;
            }
            if (nueva.length() < 6) {
                Toast.makeText(getContext(), "La nueva contraseña debe tener al menos 6 caracteres", Toast.LENGTH_SHORT).show();
                return;
            }
            if (!nueva.equals(confirmar)) {
                Toast.makeText(getContext(), "La nueva contraseña y la confirmación no coinciden", Toast.LENGTH_SHORT).show();
                return;
            }

            perfilViewModel.cambiarPassword(bearerToken, usuarioId, actual, nueva, confirmar);
        });

        binding.btnCerrarPerfil.setOnClickListener(v -> {
            if (getActivity() != null) {
                getActivity().getOnBackPressedDispatcher().onBackPressed();
            }
        });
    }

    private void observarViewModel() {
        perfilViewModel.getPerfil().observe(getViewLifecycleOwner(), perfil -> {
            if (perfil == null || binding == null) return;

            String nombres = perfil.getNombres() != null ? perfil.getNombres().trim() : "";
            String apellidos = perfil.getApellidos() != null ? perfil.getApellidos().trim() : "";
            String nombreCompleto = (nombres + " " + apellidos).trim();
            String email = perfil.getEmail() != null ? perfil.getEmail() : "";
            String rol = perfil.getRol() != null && !perfil.getRol().trim().isEmpty()
                    ? perfil.getRol().toUpperCase(Locale.getDefault())
                    : "MIEMBRO";

            binding.userName.setText(nombreCompleto.isEmpty() ? "Usuario" : nombreCompleto);
            binding.userRoleBadge.setText(rol);
            binding.userEmail.setText(email);

            binding.etNombres.setText(nombres);
            binding.etApellidos.setText(apellidos);
            binding.etDni.setText(perfil.getDocumentoIdentidad());
            binding.etFechaNacimiento.setText(formatearFechaNacimiento(perfil.getFechaNacimiento()));
            binding.etCorreo.setText(email);
            binding.etTelefonoPrincipal.setText(perfil.getTelefono());
            binding.etTelefonoAlternativo.setText(perfil.getTelefonoAlternativo());
            binding.etDireccion.setText(perfil.getDireccion());
            binding.etCiudad.setText(perfil.getCiudad());
            binding.etProvincia.setText(perfil.getEstadoProvincia());
            binding.etPais.setText(perfil.getPais());
        });

        perfilViewModel.getPasswordActualizada().observe(getViewLifecycleOwner(), actualizada -> {
            if (Boolean.TRUE.equals(actualizada) && binding != null) {
                binding.etPasswordActual.setText("");
                binding.etPasswordNueva.setText("");
                binding.etPasswordConfirmar.setText("");
            }
        });

        perfilViewModel.getCargando().observe(getViewLifecycleOwner(), cargando -> {
            if (binding == null || cargando == null) return;
            binding.editProfileButton.setEnabled(!cargando);
            binding.btnGuardarCambios.setEnabled(!cargando);
            binding.btnActualizarPassword.setEnabled(!cargando);
        });

        perfilViewModel.getMensajeEstado().observe(getViewLifecycleOwner(), mensaje -> {
            if (mensaje != null && !mensaje.trim().isEmpty()) {
                Toast.makeText(getContext(), mensaje, Toast.LENGTH_SHORT).show();
                perfilViewModel.limpiarMensajeEstado();
            }
        });
    }

    private com.example.iglesiago.ui.Perfil.PerfilUsuario construirPerfilDesdeCampos(com.example.iglesiago.ui.Perfil.PerfilUsuario actual, int usuarioId) {
        com.example.iglesiago.ui.Perfil.PerfilUsuario editado = new com.example.iglesiago.ui.Perfil.PerfilUsuario();
        editado.setUsuarioId(usuarioId);

        if (actual != null) {
            editado.setRol(actual.getRol());
            editado.setDevocionalesCount(actual.getDevocionalesCount());
            editado.setDiasActivoCount(actual.getDiasActivoCount());
        }

        editado.setNombres(texto(binding.etNombres));
        editado.setApellidos(texto(binding.etApellidos));
        editado.setDocumentoIdentidad(texto(binding.etDni));
        editado.setFechaNacimiento(texto(binding.etFechaNacimiento));
        editado.setEmail(texto(binding.etCorreo));
        editado.setTelefono(texto(binding.etTelefonoPrincipal));
        editado.setTelefonoAlternativo(texto(binding.etTelefonoAlternativo));
        editado.setDireccion(texto(binding.etDireccion));
        editado.setCiudad(texto(binding.etCiudad));
        editado.setEstadoProvincia(texto(binding.etProvincia));
        editado.setPais(texto(binding.etPais));

        return editado;
    }

    private String formatearFechaNacimiento(String fechaRaw) {
        if (fechaRaw == null || fechaRaw.trim().isEmpty()) {
            return "";
        }

        String limpia = fechaRaw.trim();
        String[] formatosEntrada = {
                "yyyy-MM-dd'T'HH:mm:ss.SSSSSSS",
                "yyyy-MM-dd'T'HH:mm:ss.SSS",
                "yyyy-MM-dd'T'HH:mm:ss",
                "yyyy-MM-dd",
                "dd/MM/yyyy"
        };

        for (String formato : formatosEntrada) {
            try {
                java.text.SimpleDateFormat sdfEntrada = new java.text.SimpleDateFormat(formato, Locale.getDefault());
                sdfEntrada.setLenient(false);
                java.util.Date fecha = sdfEntrada.parse(limpia);
                if (fecha != null) {
                    java.text.SimpleDateFormat sdfSalida = new java.text.SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                    return sdfSalida.format(fecha);
                }
            } catch (java.text.ParseException ignored) {
            }
        }

        if (limpia.length() >= 10 && limpia.charAt(4) == '-' && limpia.charAt(7) == '-') {
            String anio = limpia.substring(0, 4);
            String mes = limpia.substring(5, 7);
            String dia = limpia.substring(8, 10);
            return dia + "/" + mes + "/" + anio;
        }

        return limpia;
    }

    private String texto(TextInputEditText editText) {
        return editText.getText() != null ? editText.getText().toString().trim() : "";
    }

    private void mostrarSelectorFecha() {
        Calendar calendario = Calendar.getInstance();
        String actual = texto(binding.etFechaNacimiento);
        if (!actual.isEmpty()) {
            try {
                java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                java.util.Date fechaActual = sdf.parse(actual);
                if (fechaActual != null) {
                    calendario.setTime(fechaActual);
                }
            } catch (java.text.ParseException ignored) {
            }
        }

        DatePickerDialog dialog = new DatePickerDialog(
                requireContext(),
                (view, year, month, dayOfMonth) -> {
                    String fechaFormateada = String.format(
                            Locale.getDefault(), "%02d/%02d/%04d", dayOfMonth, month + 1, year
                    );
                    binding.etFechaNacimiento.setText(fechaFormateada);
                },
                calendario.get(Calendar.YEAR),
                calendario.get(Calendar.MONTH),
                calendario.get(Calendar.DAY_OF_MONTH)
        );
        dialog.show();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}