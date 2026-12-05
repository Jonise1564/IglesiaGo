package com.example.iglesiago.ui.Perfil;

public class PerfilUsuario {
    private int usuarioId;
    private String rol;
    private String nombres;
    private String apellidos;
    private String documentoIdentidad;
    private String fechaNacimiento;
    private String email;
    private String telefono;
    private String telefonoAlternativo;
    private String direccion;
    private String ciudad;
    private String estadoProvincia;
    private String pais;
    private int devocionalesCount;
    private int diasActivoCount;

    public PerfilUsuario() {
    }

    public int getUsuarioId() { return usuarioId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getDocumentoIdentidad() { return documentoIdentidad; }
    public void setDocumentoIdentidad(String documentoIdentidad) { this.documentoIdentidad = documentoIdentidad; }

    public String getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(String fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getTelefonoAlternativo() { return telefonoAlternativo; }
    public void setTelefonoAlternativo(String telefonoAlternativo) { this.telefonoAlternativo = telefonoAlternativo; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    public String getEstadoProvincia() { return estadoProvincia; }
    public void setEstadoProvincia(String estadoProvincia) { this.estadoProvincia = estadoProvincia; }

    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }

    public int getDevocionalesCount() { return devocionalesCount; }
    public void setDevocionalesCount(int devocionalesCount) { this.devocionalesCount = devocionalesCount; }

    public int getDiasActivoCount() { return diasActivoCount; }
    public void setDiasActivoCount(int diasActivoCount) { this.diasActivoCount = diasActivoCount; }
}