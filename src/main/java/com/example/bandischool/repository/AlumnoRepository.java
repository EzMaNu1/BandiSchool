package com.example.bandischool.repository;

import com.example.bandischool.dao.AlumnoDAO;
import com.example.bandischool.dao.AlumnoDAOMySQL;
import com.example.bandischool.model.Alumno;

import java.util.List;

public class AlumnoRepository {


    AlumnoDAO dao= new AlumnoDAOMySQL();


    public List<Alumno> listar() {
        try {
            return dao.listar();
        } catch (Exception e) {
            throw new RuntimeException("Error al listar alumnos: "+ e);
        }
    }

    public void insertar(Alumno nuevo) {
        try {
            dao.insertar(nuevo);
        } catch (Exception e) {
            throw new RuntimeException("Error al agregar alumno: "+ e);
        }
    }

    public void actualizar(Alumno alumno) {
        try {
            dao.actualizar(alumno);
        } catch (Exception e) {
            throw new RuntimeException("Error al actualizar alumno: "+ e);
        }
    }

    public void eliminar(String rut) {
        try {
            dao.eliminar(rut);
        } catch (Exception e) {
            throw new RuntimeException("Error al eliminar alumno: "+ e);
        }
    }
}
