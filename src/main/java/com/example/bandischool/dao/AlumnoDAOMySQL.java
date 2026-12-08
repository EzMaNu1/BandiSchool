package com.example.bandischool.dao;

import com.example.bandischool.conexion.ConexionBD;
import com.example.bandischool.model.Alumno;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AlumnoDAOMySQL implements AlumnoDAO{

    @Override
    public List<Alumno> obtenerTodos() throws PersistenciaException {
        try (Connection con = ConexionBD.getConnection()){
            String sql = "SELECT * FROM ALUMNO";
            try (PreparedStatement ps = con.prepareStatement(sql)){
                List<Alumno>alumnos = new ArrayList<>();
                try (ResultSet rs = ps.executeQuery()){
                    while (rs.next()){
                        Alumno nuevo = new Alumno(
                                rs.getString("rut"),
                                rs.getString("nombre"),
                                rs.getString("telefono")

                        );
                        alumnos.add(nuevo);
                    }
                    return alumnos;


                }

            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al obtener: " +e.getMessage());
        }
    }

    @Override
    public void insertar(Alumno alumno) throws PersistenciaException {
        try (Connection con = ConexionBD.getConnection()) {
            String sql = "INSERT INTO alumno VALUES (?,?,?)";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, alumno.getRut());
                ps.setString(2, alumno.getNombre());
                ps.setString(3, alumno.getTelefono());
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar el alumno: " + e.getMessage());
        }

    }

    @Override
    public void actualizar(Alumno alumno) throws PersistenciaException {
        try (Connection con = ConexionBD.getConnection()) {
            String sql = "UPDATE alumno SET nombre = ?, telefono = ? WHERE rut = ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {


                ps.setString(1, alumno.getRut());
                ps.setString(2, alumno.getNombre());
                ps.setString(3, alumno.getTelefono());
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar el alumno: " + e.getMessage());
        }

    }

    @Override
    public void eliminar(String rut) throws PersistenciaException {
        try (Connection con = ConexionBD.getConnection()) {
            String sql = "DELETE FROM alumno WHERE rut = ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, rut);
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar el alumno: " + e.getMessage());
        }
    }
}

