//package com.example.iglesiago.ui.Mensaje;
//
//import android.os.Bundle;
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//import android.widget.Toast;
//import androidx.annotation.NonNull;
//import androidx.fragment.app.Fragment;
//import androidx.recyclerview.widget.LinearLayoutManager;
//import androidx.recyclerview.widget.RecyclerView;
//import com.example.iglesiago.R;
//import com.example.iglesiago.model.Consulta;
//import com.example.iglesiago.request.ApiClient;
//import java.util.List;
//import retrofit2.Call;
//import retrofit2.Callback;
//import retrofit2.Response;
//
//public class MensajesFragment extends Fragment {
//    private RecyclerView recyclerView;
//    private MensajeAdapter adapter;
//
//    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
//        View root = inflater.inflate(R.layout.fragment_mensajes_list, container, false);
//
//        recyclerView = root.findViewById(R.id.rvMensajesAdmin);
//        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
//
//        obtenerDatos();
//        return root;
//    }
//
//    private void obtenerDatos() {
//        // Obtenés el token que guardaste en el Login (SharedPreferences) a través de ApiClient
//        String token = ApiClient.leerToken(requireContext());
//
//        ApiClient.getApiIglesiaGo().getConsultas(token).enqueue(new Callback<List<Consulta>>() {
//            @Override
//            public void onResponse(Call<List<Consulta>> call, Response<List<Consulta>> response) {
//                if (response.isSuccessful() && response.body() != null) {
//                    adapter = new MensajeAdapter(response.body());
//                    recyclerView.setAdapter(adapter);
//                } else {
//                    Toast.makeText(getContext(), "Error al cargar mensajes", Toast.LENGTH_SHORT).show();
//                }
//            }
//
//            @Override
//            public void onFailure(Call<List<Consulta>> call, Throwable t) {
//                Toast.makeText(getContext(), "Fallo de conexión", Toast.LENGTH_SHORT).show();
//            }
//        });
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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.iglesiago.R;

public class MensajesFragment extends Fragment {

    private MensajesViewModel mViewModel;
    private RecyclerView recyclerView;
    private MensajeAdapter adapter;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_mensajes_list, container, false);

        recyclerView = root.findViewById(R.id.rvMensajesAdmin);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Inicializamos el ViewModel
        mViewModel = new ViewModelProvider(this).get(MensajesViewModel.class);

        return root;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 1. Observar la lista de consultas
        mViewModel.getListaConsultas().observe(getViewLifecycleOwner(), consultas -> {
            adapter = new MensajeAdapter(consultas);
            recyclerView.setAdapter(adapter);
        });

        // 2. Observar posibles errores
        mViewModel.getMensajeError().observe(getViewLifecycleOwner(), error -> {
            if (error != null) {
                Toast.makeText(getContext(), error, Toast.LENGTH_SHORT).show();
            }
        });

        // 3. Cargar datos inicialmente
        mViewModel.obtenerConsultas();
    }
}
