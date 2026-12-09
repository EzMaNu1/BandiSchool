package com.example.bandischool.dao;

import com.example.bandischool.model.Alumno;

import java.sql.SQLException;
import java.util.List;

public interface AlumnoDAO {

    List<Alumno> listar() throws SQLException;

    void insertar(Alumno alumno) throws SQLException;

    void actualizar(Alumno alumno) throws SQLException;

    void eliminar(String rut) throws SQLException;


}
