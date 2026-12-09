package com.example.bandischool.dao;

import com.example.bandischool.model.Alumno;

import java.sql.SQLException;
import java.util.List;

public interface AlumnoDAO {

    List<Alumno> listar() throws PersistenciaException; // corresponde al listar

    void insertar(Alumno nuevo) throws PersistenciaException; // corresponde al agregar

    void actualizar(Alumno alumno) throws PersistenciaException;

    void eliminar(String rut) throws PersistenciaException;


}
