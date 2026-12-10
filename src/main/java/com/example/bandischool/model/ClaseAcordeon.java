package com.example.bandischool.model;

public class ClaseAcordeon  extends Clase {

    private String nivel; // inicial, intermedio o avanzado
    private boolean salaPractica; //si necesita sala de practica

    public ClaseAcordeon(String codigo, Alumno alumno, String fecha, int duracionHoras, String estado, String nivel, boolean salaPractica) {
        super(codigo, alumno, fecha, duracionHoras, estado);
        this.nivel = nivel;
        this.salaPractica = salaPractica;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        if (nivel == null || nivel.isEmpty()) {
            throw new IllegalArgumentException("ERROR: Debes seleccionar un nivel!.");
        }
        if (!"inicial".equalsIgnoreCase(nivel)
                && !"intermedio".equalsIgnoreCase(nivel)
                && !"avanzado".equalsIgnoreCase(nivel)) {
            throw new IllegalArgumentException("ERROR: Nivel inválido.");
        }
        this.nivel = nivel;
    }

    public boolean isSalaPractica() {
        return salaPractica;
    }

    public void setSalaPractica(boolean salaPractica) {
        this.salaPractica = salaPractica;
    }
    @Override
    public double recargo() {
        if("avanzado".equalsIgnoreCase(nivel)){
            return 5000;
        }
        return 0;
    }

    @Override
    public double calcularCosto() {
        return (getDuracionHoras() * 15000)+ recargo();
    }


}
