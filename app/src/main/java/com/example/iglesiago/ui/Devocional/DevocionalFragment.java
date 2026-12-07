package com.example.iglesiago.ui.Devocional;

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

import com.example.iglesiago.R;
import com.example.iglesiago.databinding.FragmentDevocionalBinding;

public class DevocionalFragment extends Fragment {

    private FragmentDevocionalBinding binding;
    private DevocionalViewModel devocionalViewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        devocionalViewModel = new ViewModelProvider(this).get(DevocionalViewModel.class);

        binding = FragmentDevocionalBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        binding.rvEnsenanzas.setLayoutManager(new LinearLayoutManager(getContext()));

        devocionalViewModel.getListaEnsenanzas().observe(getViewLifecycleOwner(), ensenanzas -> {
            if (ensenanzas != null && getContext() != null) {
                EnsenanzaAdapter adapter = new EnsenanzaAdapter(
                        ensenanzas,
                        getContext(),
                        devocionalViewModel::seleccionarEnsenanza
                );
                binding.rvEnsenanzas.setAdapter(adapter);
            }
        });

        devocionalViewModel.getNavegarADetalle().observe(getViewLifecycleOwner(), args -> {
            if (args != null) {
                abrirFragmentDetalle(args);
                devocionalViewModel.limpiarNavegacion();
            }
        });

        devocionalViewModel.getError().observe(getViewLifecycleOwner(), error -> {
            if (error != null && getContext() != null) {
                Toast.makeText(getContext(), error, Toast.LENGTH_SHORT).show();
                devocionalViewModel.limpiarError();
            }
        });

        devocionalViewModel.cargarEnsenanzas();

        return root;
    }

    private void abrirFragmentDetalle(Bundle args) {
        try {
            // Si agregás el destino en res/navigation/mobile_navigation.xml con id @+id/detalleEnsenanzaFragment:
            Navigation.findNavController(requireView()).navigate(R.id.detalleEnsenanzaFragment, args);
        } catch (Exception e) {
            // Fallback directo con FragmentManager si aún no está declarado en mobile_navigation.xml
            DetalleEnsenanzaFragment fragment = new DetalleEnsenanzaFragment();
            fragment.setArguments(args);

            int containerId = ((ViewGroup) requireView().getParent()).getId();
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