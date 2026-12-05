package com.example.iglesiago;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.navigation.NavController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.example.iglesiago.databinding.ActivityMainBinding;
import com.example.iglesiago.request.ApiClient;
import com.example.iglesiago.request.SessionTimeoutManager;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    private AppBarConfiguration mAppBarConfiguration;
    private ActivityMainBinding binding;
    private SessionTimeoutManager sessionTimeoutManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.appBarMain.toolbar);

        DrawerLayout drawer = binding.drawerLayout;
        NavigationView navigationView = binding.navView;

        mAppBarConfiguration = new AppBarConfiguration.Builder(
                R.id.nav_inicio, R.id.nav_iniciar_sesion, R.id.nav_devocional, R.id.nav_mensajes, R.id.nav_perfil)
                .setOpenableLayout(drawer)
                .build();

        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        NavigationUI.setupActionBarWithNavController(this, navController, mAppBarConfiguration);
        NavigationUI.setupWithNavController(navigationView, navController);

        navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_salir) {
                cerrarSesion();
                return true;
            }

            // Bloquea acceso directo si no hay token
            if ((id == R.id.nav_perfil || id == R.id.nav_mensajes) && !tieneTokenValido()) {
                drawer.closeDrawers();
                Toast.makeText(this, "Iniciá sesión para acceder", Toast.LENGTH_SHORT).show();
                navController.navigate(R.id.nav_iniciar_sesion);
                return true;
            }

            boolean handled = NavigationUI.onNavDestinationSelected(item, navController);
            if (handled) {
                drawer.closeDrawers();
            }
            return handled;
        });

        sessionTimeoutManager = new SessionTimeoutManager(this::cerrarSesionPorInactividad);
    }

    private boolean tieneTokenValido() {
        String token = ApiClient.leerToken(this);
        return token != null && !token.trim().isEmpty();
    }

    @Override
    protected void onResume() {
        super.onResume();
        invalidateOptionsMenu();
        if (sessionTimeoutManager != null && tieneSesionActiva()) {
            sessionTimeoutManager.iniciar();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (sessionTimeoutManager != null) {
            sessionTimeoutManager.detener();
        }
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent ev) {
        if (sessionTimeoutManager != null && tieneSesionActiva()) {
            sessionTimeoutManager.reiniciar();
        }
        return super.dispatchTouchEvent(ev);
    }

    private boolean tieneSesionActiva() {
        SharedPreferences prefs = getSharedPreferences("IglesiaGoPrefs", Context.MODE_PRIVATE);
        boolean modoInvitado = prefs.getBoolean("modoInvitado", false);
        return tieneTokenValido() || modoInvitado;
    }

    private void limpiarEstadoSesion() {
        ApiClient.borrarToken(this);
        SharedPreferences prefs = getSharedPreferences("IglesiaGoPrefs", Context.MODE_PRIVATE);
        prefs.edit()
                .remove("token")
                .putBoolean("modoInvitado", false)
                .apply();
    }

    private void cerrarSesionPorInactividad() {
        if (sessionTimeoutManager != null) {
            sessionTimeoutManager.detener();
        }

        limpiarEstadoSesion();

        DrawerLayout drawer = findViewById(R.id.drawer_layout);
        if (drawer != null) {
            drawer.closeDrawers();
        }

        invalidateOptionsMenu();

        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        NavOptions navOptions = new NavOptions.Builder()
                .setPopUpTo(navController.getGraph().getStartDestinationId(), true)
                .build();

        navController.navigate(R.id.nav_iniciar_sesion, null, navOptions);
        Toast.makeText(this, "Hace mucho que te fuiste", Toast.LENGTH_SHORT).show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }

    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        return NavigationUI.navigateUp(navController, mAppBarConfiguration)
                || super.onSupportNavigateUp();
    }

    private void cerrarSesion() {
        if (sessionTimeoutManager != null) {
            sessionTimeoutManager.detener();
        }

        limpiarEstadoSesion();

        DrawerLayout drawer = findViewById(R.id.drawer_layout);
        drawer.closeDrawers();

        invalidateOptionsMenu();

        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        navController.navigate(R.id.nav_inicio);

        Toast.makeText(this, "Sesión cerrada", Toast.LENGTH_SHORT).show();
    }

    @Override
    public boolean onPrepareOptionsMenu(Menu menu) {
        SharedPreferences prefs = getSharedPreferences("IglesiaGoPrefs", Context.MODE_PRIVATE);
        boolean modoInvitado = prefs.getBoolean("modoInvitado", false);
        boolean tieneToken = tieneTokenValido();

        NavigationView navigationView = findViewById(R.id.nav_view);
        Menu drawerMenu = navigationView.getMenu();

        MenuItem itemSalir = drawerMenu.findItem(R.id.nav_salir);
        MenuItem itemLogin = drawerMenu.findItem(R.id.nav_iniciar_sesion);
        MenuItem itemMensajes = drawerMenu.findItem(R.id.nav_mensajes);
        MenuItem itemPerfil = drawerMenu.findItem(R.id.nav_perfil); // Verificá que coincida con el ID en tu XML de menú

        if (tieneToken || modoInvitado) {
            if (itemSalir != null) itemSalir.setVisible(true);
            if (itemLogin != null) itemLogin.setVisible(false);
            if (itemMensajes != null) itemMensajes.setVisible(tieneToken);
            if (itemPerfil != null) itemPerfil.setVisible(tieneToken);
        } else {
            if (itemSalir != null) itemSalir.setVisible(false);
            if (itemLogin != null) itemLogin.setVisible(true);
            if (itemMensajes != null) itemMensajes.setVisible(false);
            if (itemPerfil != null) itemPerfil.setVisible(false);
        }

        return super.onPrepareOptionsMenu(menu);
    }
}



