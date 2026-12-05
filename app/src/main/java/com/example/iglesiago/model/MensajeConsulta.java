package com.example.iglesiago.model;

import com.google.gson.annotations.SerializedName;

public class MensajeConsulta {

    @SerializedName("Id") // Coincide con C#
    private int id;

    @SerializedName("ConsultaId") // Coincide con C#
    private int consultaId;

    @SerializedName("TipoRemitente") // Coincide con C#
    private String tipoRemitente;

    @SerializedName("CuerpoMensaje") // Coincide con C#
    private String cuerpoMensaje;

    @SerializedName("FechaEnvio") // Coincide con C#
    private String fechaEnvio;

    public MensajeConsulta() {}

    // Constructor ajustado para que por defecto sea "Admin" al responder desde la App
    public MensajeConsulta(int consultaId, String cuerpoMensaje) {
        this.consultaId = consultaId;
        this.cuerpoMensaje = cuerpoMensaje;
        this.tipoRemitente = "Admin";
    }

    // Getters y Setters...
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getConsultaId() { return consultaId; }
    public void setConsultaId(int consultaId) { this.consultaId = consultaId; }
    public String getTipoRemitente() { return tipoRemitente; }
    public void setTipoRemitente(String tipoRemitente) { this.tipoRemitente = tipoRemitente; }
    public String getCuerpoMensaje() { return cuerpoMensaje; }
    public void setCuerpoMensaje(String cuerpoMensaje) { this.cuerpoMensaje = cuerpoMensaje; }
    public String getFechaEnvio() { return fechaEnvio; }
    public void setFechaEnvio(String fechaEnvio) { this.fechaEnvio = fechaEnvio; }
}