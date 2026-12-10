package com.example.bandischool.model;

public class Alumno {
        private String rut;
        private String nombre;
        private String telefono;

    public Alumno(String rut, String nombre, String telefono) {
        this.rut = rut;
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if(rut == null || rut.isEmpty()){
            throw new IllegalArgumentException("ERROR: El rut es obligatorio!.");

        }
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if(nombre == null || nombre.isEmpty()){
            throw new IllegalArgumentException("ERROR: El nombre es obligatorio!.");
        }
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if(telefono == null || telefono.isEmpty()){
            throw new IllegalArgumentException("ERROR: El telefono es obligatorio (+569 --------)");

        }
        this.telefono = telefono;
    }
}
