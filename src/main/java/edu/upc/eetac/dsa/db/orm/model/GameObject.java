package edu.upc.eetac.dsa.db.orm.model;

import java.util.UUID;

public class GameObject {

    // ---- ATRIBUTOS ----
    private String id;
    private String nombre;
    private String descripcion;
    private String tipo;
    private int precio;


    // ---- CONSTRUCTORES ----
    public GameObject() {

    }

    public GameObject(String nombre, String descripcion, String tipo, int precio) {
        this.id = UUID.randomUUID().toString();
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.tipo = tipo;
        this.precio = precio;
    }

    // ---- GETTERS ----
    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getTipo() {
        return tipo;
    }

    public int getPrecio() {
        return precio;
    }


    // ---- SETTERS ----
    public void setId(String id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }
}
