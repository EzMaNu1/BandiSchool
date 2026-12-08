package com.example.bandischool.model;

public class ClaseGuitarra extends Clase{

    private String tipoGuitarra;
    private boolean incluyeInstrumento;

    public ClaseGuitarra(String codigo, Alumno alumno, String fecha, int duracionHoras, String estado, String tipoGuitarra, boolean incluyeInstrumento) {
        super(codigo, alumno, fecha, duracionHoras, estado);
        this.tipoGuitarra = tipoGuitarra;
        this.incluyeInstrumento = incluyeInstrumento;
    }

    public String getTipoGuitarra() {
        return tipoGuitarra;
    }

    public void setTipoGuitarra(String tipoGuitarra) {
        this.tipoGuitarra = tipoGuitarra;
    }

    public boolean isIncluyeInstrumento() {
        return incluyeInstrumento;
    }

    public void setIncluyeInstrumento(boolean incluyeInstrumento) {
        this.incluyeInstrumento = incluyeInstrumento;
    }

    @Override
    public double calcularCosto() {
        return 0;
    }
}
