package com.example.bandischool.dao;

import com.example.bandischool.conexion.ConexionBD;
import com.example.bandischool.model.Alumno;
import com.example.bandischool.model.Clase;
import com.example.bandischool.model.ClaseAcordeon;
import com.example.bandischool.model.ClaseGuitarra;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClaseDAOMySQL implements ClaseDAO{

    @Override
    public List<Clase> obtenerTodos() throws PersistenciaException {
        try (Connection con = ConexionBD.getConnection()){
            String sql = "SELECT * FROM CLASE";
            try (PreparedStatement ps = con.prepareStatement(sql)){
                List<Clase>clases = new ArrayList<>();

                try (ResultSet rs = ps.executeQuery()){
                    while (rs.next()){
                        Alumno alumno = new Alumno(
                                rs.getString("rut"),
                                rs.getString("nombre"),
                                rs.getString("telefono")

                        );
                        Clase nueva;

                        String tipo = rs.getString("id_tipo");
                        if (tipo.equalsIgnoreCase("Guitarra")){
                            nueva = new ClaseGuitarra(
                                    rs.getString("codigo"),
                                    alumno,
                                    rs.getString("fecha"),
                                    rs.getInt("duracionHoras"),
                                    rs.getString("estado"),
                                    rs.getString("tipo_guitarra"),
                                    rs.getBoolean("modalidad")

                            );
                        } else {
                            nueva = new ClaseAcordeon(
                                    rs.getString("codigo"),
                                    alumno,
                                    rs.getString("fecha"),
                                    rs.getInt("duracionHoras"),
                                    rs.getString("estado"),
                                    rs.getString("nivel"),
                                    rs.getBoolean("salaPractica")

                            );



                        }
                        clases.add(nueva);



                    }
                    return clases;

                }

            }

        } catch (SQLException e) {
            throw new PersistenciaException("Error al obtener las clases: " + e.getMessage());
        }
    }

    @Override
    public void insertar(Clase clase) throws PersistenciaException {
        try (Connection con = ConexionBD.getConnection()) {
            String sql = "INSERT INTO CLASE VALUES (?,?,?,?,?,?,?,?,?,?)";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, clase.getCodigo());
                ps.setString(2,clase.getFecha());
                ps.setInt(3,clase.getDuracionHoras());
                ps.setString(5, clase.getEstado());
                ps.setString(6, clase.getAlumno().getRut());
                if (clase instanceof ClaseGuitarra){
                    ps.setInt(4,1);
                    ps.setString(7, ((ClaseGuitarra) clase).getTipoGuitarra());
                    ps.setBoolean(8 , ((ClaseGuitarra) clase).isModalidad() );
                    ps.setString(9, null);
                    ps.setString(10, null);

                }else {
                    ps.setInt(4,2);
                    ps.setString(7, null);
                    ps.setString(8, null);
                    ps.setString(9, ((ClaseAcordeon)clase).getNivel());
                    ps.setBoolean(10, ((ClaseAcordeon)clase).isSalaPractica());

                }
                ps.executeUpdate();


            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al insertar clases:" +e.getMessage());
        }



    }

    @Override
    public void actualizar(Clase clase) throws PersistenciaException {
        try (Connection con = ConexionBD.getConnection()) {
            String sql = "UPDATE clase SET fecha = ?, duracion = ?, id_tipo = ?, estado = ?, " +
                    "rut_alumno = ?, tipo_guitarra = ?, modalidad = ?, nivel = ?, sala_practica = ? " +
                    "WHERE codigo = ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, clase.getFecha());
                ps.setInt(2, clase.getDuracionHoras());
                ps.setString(4, clase.getEstado());
                ps.setString(5, clase.getAlumno().getRut());

                if (clase instanceof ClaseGuitarra) {

                    ps.setInt(3, 1);
                    ps.setString(6, ((ClaseGuitarra) clase).getTipoGuitarra());
                    ps.setBoolean(7, ((ClaseGuitarra) clase).isModalidad());
                    ps.setString(8, null);
                    ps.setObject(9, null);
                } else {
                    ps.setInt(3, 2);
                    ps.setString(6, null);
                    ps.setObject(7, null);
                    ps.setString(8, ((ClaseAcordeon)clase).getNivel());
                    ps.setBoolean(9, ((ClaseAcordeon)clase).isSalaPractica());
                }
                ps.setString(10, clase.getCodigo());
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar la clase: " + e.getMessage());
        }



    }

    @Override
    public void eliminar(String codigo) throws PersistenciaException {
        try (Connection con = ConexionBD.getConnection()) {
            String sql = "DELETE FROM CLASE WHERE CODIGO = ?";
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, codigo);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar la clase: " +e.getMessage() );
        }


    }


}
