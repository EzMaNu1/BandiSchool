package com.example.bandischool.model;

public abstract class Clase implements ConRecargo{

    private final String codigo;
    private Alumno alumno;
    private String fecha; //el formato de la fecha sera dd/mm/aaaa
    private int duracionHoras;
    private String estado;

    protected Clase(String codigo, Alumno alumno, String fecha, int duracionHoras, String estado) {
        if (codigo == null || !codigo.matches("^CLS-\\d{4}$")) {
            throw new IllegalArgumentException("ERROR: Ingrese el codigo en formato: CLS-0000.");
        }
        if (duracionHoras < 1 || duracionHoras > 4) {
            throw new IllegalArgumentException("ERROR: La duración debe estar entre 1 y 4 horas!");
        }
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
        if(alumno == null){
            throw new IllegalArgumentException("ERROR: Debes ingresar un alumno valido!.");
        }
        this.alumno = alumno;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        if(fecha == null || fecha.isEmpty()){
            throw new IllegalArgumentException("ERROR: Ingrese una fecha valida (DD/MM/AAAA)!.");
        }
        this.fecha = fecha;
    }

    public int getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(int duracionHoras) {
        if(duracionHoras < 1 || duracionHoras >4){
            throw new IllegalArgumentException("ERROR: La duración debe estar entre 1 y 4 horas!.");
        }
        this.duracionHoras = duracionHoras;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if(estado == null){
            throw new IllegalArgumentException("ERROR: Selecciona un estado valido!.");
        }
        this.estado = estado;
    }

    public abstract double calcularCosto();

    @Override
    public double recargo() {
        return 0;
    }
}
