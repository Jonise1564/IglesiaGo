//package com.example.iglesiago.model;
//
//import com.google.gson.annotations.SerializedName;
//import java.io.Serializable;
//import java.util.List;
//
//public class Consulta implements Serializable {
//
//    @SerializedName("Id")
//    private int id;
//
//    @SerializedName("NombreRemitente")
//    private String nombreRemitente;
//
//    @SerializedName("Telefono")
//    private String telefono;
//
//    @SerializedName("Mail")
//    private String mail;
//
//    @SerializedName("Mensaje")
//    private String mensaje;
//
//    @SerializedName("Atendido")
//    private boolean atendido;
//
//    @SerializedName("FechaCreacion")
//    private String fechaCreacion;
//
//    @SerializedName("Mensajes")
//    private List<MensajeConsulta> mensajes;
//
//    // Constructor vacío para GSON
//    public Consulta() {}
//
//    // Getters y Setters
//    public int getId() { return id; }
//    public void setId(int id) { this.id = id; }
//
//    public String getNombreRemitente() { return nombreRemitente; }
//    public void setNombreRemitente(String nombreRemitente) { this.nombreRemitente = nombreRemitente; }
//
//    public String getTelefono() { return telefono; }
//    public void setTelefono(String telefono) { this.telefono = telefono; }
//
//    public String getMail() { return mail; }
//    public void setMail(String mail) { this.mail = mail; }
//
//    public String getMensaje() { return mensaje; }
//    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
//
//    public boolean isAtendido() { return atendido; }
//    public void setAtendido(boolean atendido) { this.atendido = atendido; }
//
//    public String getFechaCreacion() { return fechaCreacion; }
//    public void setFechaCreacion(String fechaCreacion) { this.fechaCreacion = fechaCreacion; }
//
//    public List<MensajeConsulta> getMensajes() { return mensajes; }
//    public void setMensajes(List<MensajeConsulta> mensajes) { this.mensajes = mensajes; }
//}





package com.example.iglesiago.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

public class Consulta implements Serializable {

    @SerializedName("id")
    private int id;

    @SerializedName("nombreRemitente")
    private String nombreRemitente;

    @SerializedName("telefono")
    private String telefono;

    @SerializedName("mail")
    private String mail;

    @SerializedName("mensaje")
    private String mensaje;

    @SerializedName("atendido")
    private boolean atendido;

    @SerializedName("fechaCreacion")
    private String fechaCreacion;

    @SerializedName("mensajes")
    private List<MensajeConsulta> mensajes;

    public Consulta() {}

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombreRemitente() { return nombreRemitente; }
    public void setNombreRemitente(String nombreRemitente) { this.nombreRemitente = nombreRemitente; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getMail() { return mail; }
    public void setMail(String mail) { this.mail = mail; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }

    public boolean isAtendido() { return atendido; }
    public void setAtendido(boolean atendido) { this.atendido = atendido; }

    public String getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(String fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public List<MensajeConsulta> getMensajes() { return mensajes; }
    public void setMensajes(List<MensajeConsulta> mensajes) { this.mensajes = mensajes; }
}