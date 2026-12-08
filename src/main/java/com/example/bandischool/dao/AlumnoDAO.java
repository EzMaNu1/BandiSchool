package com.example.bandischool.dao;

import com.example.bandischool.model.Alumno;

import java.sql.SQLException;
import java.util.List;

public interface AlumnoDAO {

    List<Alumno> obtenerTodos() throws PersistenciaException;

    void insertar(Alumno alumno) throws PersistenciaException;

    void actualizar(Alumno alumno) throws PersistenciaException;

    void eliminar(String rut) throws PersistenciaException;

    Alumno buscarPorRut(String rut) throws PersistenciaException;
}
