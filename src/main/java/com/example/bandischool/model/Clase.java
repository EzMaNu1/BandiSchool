package com.example.bandischool.model;

public abstract class Clase implements ConRecargo{

    private final String codigo;
    private Alumno alumno;
    private String fecha; //el formato de la fecha sera dd/mm/aaaa
    private int duracionHoras;
    private String estado;

    protected Clase(String codigo, Alumno alumno, String fecha, int duracionHoras, String estado) {
        this.codigo = codigo;
        this.alumno = alumno;
        this.fecha = fecha;
        this.duracionHoras = duracionHoras;
        this.estado = estado;
    }

    public String getCodigo() {
        return codigo;
    }

    public Alumno getAlumno() {
        return alumno;
    }

    public void setAlumno(Alumno alumno) {
        this.alumno = alumno;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public int getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(int duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public abstract double calcularCosto();

    @Override
    public double recargo() {
        return 0;
    }
}
