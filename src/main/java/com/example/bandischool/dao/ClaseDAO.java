package com.example.bandischool.dao;

import com.example.bandischool.model.Clase;

import java.sql.SQLException;
import java.util.List;

public interface ClaseDAO {

    List<Clase> obtenerTodos() throws PersistenciaException;

    void insertar(Clase clase) throws PersistenciaException;

    void actualizar(Clase clase) throws PersistenciaException;

    void eliminar(String codigo) throws PersistenciaException;

    Clase buscarPorCodigo(String codigo) throws PersistenciaException;

    int contarPorAlumno(String rut) throws PersistenciaException;

    int contarPorTipoExcluyendoEstado(String tipo, String estadoExcluido) throws PersistenciaException;


}
