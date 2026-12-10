package com.example.bandischool.dao;

import com.example.bandischool.model.Clase;

import java.sql.SQLException;
import java.util.List;

public interface ClaseDAO {

    List<Clase> listar() throws SQLException;

    void insertar(Clase nueva) throws SQLException;

    void actualizar(Clase clase) throws SQLException;

    void eliminar(String codigo) throws SQLException;




}
