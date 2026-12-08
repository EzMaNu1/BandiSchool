package com.example.bandischool.model;

public class ClaseGuitarra extends Clase{

    private String tipoGuitarra;
    private boolean modalidad; //presencial  o domicilio


    public ClaseGuitarra(String codigo, Alumno alumno, String fecha, int duracionHoras, String estado, String tipoGuitarra, boolean modalidad) {
        super(codigo, alumno, fecha, duracionHoras, estado);
        this.tipoGuitarra = tipoGuitarra;
        this.modalidad = modalidad;
    }

    public String getTipoGuitarra() {
        return tipoGuitarra;
    }

    public void setTipoGuitarra(String tipoGuitarra) {
        this.tipoGuitarra = tipoGuitarra;
    }

    public boolean isModalidad() {
        return modalidad;
    }

    public void setModalidad(boolean modalidad) {
        this.modalidad = modalidad;
    }

    @Override
    public double calcularCosto() {
        return 0;
    }
}
