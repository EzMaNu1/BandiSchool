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
        if(tipoGuitarra == null || tipoGuitarra.isEmpty()){
            throw new IllegalArgumentException("ERROR: Debes ingresar un tipo de guitarra!.");

        }
        if (!"Acústica".equalsIgnoreCase(tipoGuitarra) && !"Eléctrica".equalsIgnoreCase(tipoGuitarra)) {
            throw new IllegalArgumentException("ERROR: Tipo de guitarra inválido.");

        }
        this.tipoGuitarra = tipoGuitarra;
    }

    public boolean isModalidad() {
        return modalidad;
    }

    public void setModalidad(boolean modalidad) {
        this.modalidad = modalidad;
    }

    @Override
    public double recargo() {
        if (modalidad == true) { //si la modalidad es true = significa que es a domicilio por ende se le hace un recargo
            return 4000;
        }
        return 0;
    }

    @Override
    public double calcularCosto() {
        return (getDuracionHoras() * 12000) + recargo();
    }
}
