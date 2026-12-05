//
//
//package com.example.iglesiago.ui.Mensaje;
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
//import com.example.iglesiago.databinding.FragmentDetalleMensajeBinding;
//import com.example.iglesiago.model.MensajeConsulta;
//import com.example.iglesiago.request.ApiClient;
//
//import okhttp3.ResponseBody;
//import retrofit2.Call;
//import retrofit2.Callback;
//import retrofit2.Response;
//
//public class DetalleMensajeFragment extends Fragment {
//
//    private DetalleMensajeViewModel mViewModel;
//    private FragmentDetalleMensajeBinding binding;
//
//    @Override
//    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
//        binding = FragmentDetalleMensajeBinding.inflate(inflater, container, false);
//        mViewModel = new ViewModelProvider(this).get(DetalleMensajeViewModel.class);
//        return binding.getRoot();
//    }
//
//    @Override
//    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
//        super.onViewCreated(view, savedInstanceState);
//
//        // 1. Cargar datos iniciales (Asegurarse que el Adapter pase el "id")
//        if (getArguments() != null) {
//            mViewModel.setIdConsulta(getArguments().getInt("id")); // Necesario para el POST
//            mViewModel.cargarDatos(
//                    getArguments().getString("nombre"),
//                    getArguments().getString("mensaje"),
//                    getArguments().getString("email")
//            );
//        }
//
//        // 2. Observar ViewModel
//        mViewModel.getNombre().observe(getViewLifecycleOwner(), nombre -> binding.tvDetalleNombre.setText("De: " + nombre));
//        mViewModel.getMensajeOriginal().observe(getViewLifecycleOwner(), msj -> binding.tvDetalleMensaje.setText(msj));
//        mViewModel.getErrorValidacion().observe(getViewLifecycleOwner(), error -> binding.etRespuesta.setError(error));
//
//        // 3. Acción del botón: Enviar a la Base de Datos
//        binding.btnEnviarRespuesta.setOnClickListener(v -> {
//            String textoRespuesta = binding.etRespuesta.getText().toString().trim();
//            if (mViewModel.validarRespuesta(textoRespuesta)) {
//                enviarRespuestaAlBackend(textoRespuesta);
//            }
//        });
//    }
//
//    private void enviarRespuestaAlBackend(String cuerpoRespuesta) {
//        binding.btnEnviarRespuesta.setEnabled(false); // Evitar múltiples clicks
//
//        String token = ApiClient.leerToken(requireContext());
//        int idConsulta = getArguments().getInt("id");
//
//        // Creamos el objeto para el Body del POST
//        MensajeConsulta respuesta = new MensajeConsulta(idConsulta, cuerpoRespuesta);
//        respuesta.setTipoRemitente("Admin"); // Identificamos que responde el administrador
//
//        ApiClient.getApiIglesiaGo().responderConsulta(token, respuesta).enqueue(new Callback<ResponseBody>() {
//            @Override
//            public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
//                if (response.isSuccessful()) {
//                    Toast.makeText(getContext(), "Respuesta guardada en el sistema", Toast.LENGTH_SHORT).show();
//                    binding.etRespuesta.setText("");
//                    // Volvemos a la lista de mensajes tras el éxito
//                    Navigation.findNavController(requireView()).popBackStack();
//                } else {
//                    Toast.makeText(getContext(), "Error del servidor: " + response.code(), Toast.LENGTH_SHORT).show();
//                    binding.btnEnviarRespuesta.setEnabled(true);
//                }
//            }
//
//            @Override
//            public void onFailure(Call<ResponseBody> call, Throwable t) {
//                Toast.makeText(getContext(), "Error de conexión con la API", Toast.LENGTH_SHORT).show();
//                binding.btnEnviarRespuesta.setEnabled(true);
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



package com.example.iglesiago.ui.Mensaje;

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
import com.example.iglesiago.databinding.FragmentDetalleMensajeBinding;

public class DetalleMensajeFragment extends Fragment {

    private DetalleMensajeViewModel mViewModel;
    private FragmentDetalleMensajeBinding binding;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentDetalleMensajeBinding.inflate(inflater, container, false);
        mViewModel = new ViewModelProvider(this).get(DetalleMensajeViewModel.class);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 1. Pasar datos al ViewModel
        if (getArguments() != null) {
            mViewModel.setIdConsulta(getArguments().getInt("id"));
            mViewModel.cargarDatos(
                    getArguments().getString("nombre"),
                    getArguments().getString("mensaje")
            );
        }

        // 2. Observar cambios en el ViewModel (UI Updates)
        mViewModel.getNombre().observe(getViewLifecycleOwner(), nombre -> binding.tvDetalleNombre.setText("De: " + nombre));
        mViewModel.getMensajeOriginal().observe(getViewLifecycleOwner(), msj -> binding.tvDetalleMensaje.setText(msj));
        mViewModel.getErrorValidacion().observe(getViewLifecycleOwner(), error -> binding.etRespuesta.setError(error));

        // 3. Observar estados de la API
        mViewModel.getRespuestaGuardada().observe(getViewLifecycleOwner(), exito -> {
            if (exito) {
                Toast.makeText(getContext(), "Respuesta guardada con éxito", Toast.LENGTH_SHORT).show();
                Navigation.findNavController(requireView()).popBackStack();
            }
        });

        mViewModel.getMensajeErrorApi().observe(getViewLifecycleOwner(), error -> {
            if (error != null) {
                Toast.makeText(getContext(), error, Toast.LENGTH_SHORT).show();
                binding.btnEnviarRespuesta.setEnabled(true);
            }
        });

        // 4. Acción del botón
        binding.btnEnviarRespuesta.setOnClickListener(v -> {
            binding.btnEnviarRespuesta.setEnabled(false); // Deshabilitar mientras procesa
            mViewModel.enviarRespuesta(binding.etRespuesta.getText().toString());
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}