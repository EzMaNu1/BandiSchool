package com.example.bandischool.repository;

import com.example.bandischool.dao.ClaseDAO;
import com.example.bandischool.dao.ClaseDAOMySQL;
import com.example.bandischool.model.Clase;
import com.example.bandischool.model.ClaseAcordeon;
import com.example.bandischool.model.ClaseGuitarra;

import java.util.List;

public class ClaseRepository {

    ClaseDAO dao = new ClaseDAOMySQL();

    public List<Clase> listar() {
        try {
            return dao.listar();
        } catch (Exception e) {
            throw new RuntimeException("Error al listar clases!. " + e);
        }
    }

    public void insertar(Clase nueva) {
        try {
            List<Clase> actuales = dao.listar();
            int porAlumno = 0; //Contadores para saber cuantas clases tiene un alumno ya registradas
            int guitarraActivas = 0;
            int acordeonActivas = 0;

            for (Clase c : actuales) {
                if (c.getAlumno().getRut().equalsIgnoreCase(nueva.getAlumno().getRut())) {
                    porAlumno++;
                }
                if (!"Realizada".equalsIgnoreCase(c.getEstado())) {
                    if (c instanceof ClaseGuitarra) {
                        guitarraActivas++;
                    } else if (c instanceof ClaseAcordeon) {
                        acordeonActivas++;
                    }
                }
            }

            if (porAlumno >= 4) {
                throw new RuntimeException("El alumno ya alcanzó el máximo de 4 clases registradas.");
            }
            if (nueva instanceof ClaseGuitarra && !"Realizada".equalsIgnoreCase(nueva.getEstado()) && guitarraActivas >= 6) {
                throw new RuntimeException("No se puede registrar: se alcanzó el máximo de 6 clases de guitarra.");
            }
            if (nueva instanceof ClaseAcordeon && !"Realizada".equalsIgnoreCase(nueva.getEstado()) && acordeonActivas >= 4) {
                throw new RuntimeException("No se puede registrar: se alcanzó el máximo de 4 clases de acordeón.");
            }

            dao.insertar(nueva);
        } catch (RuntimeException rte) {
            throw rte;
        } catch (Exception e) {
            throw new RuntimeException("Error al agregar clase: "+e);
        }
    }

    public void actualizar(Clase clase) {
        try {
            dao.actualizar(clase);
        } catch (Exception e) {
            throw new RuntimeException("Error al actualizar clase: "+e);
        }
    }

    public void eliminar(String codigo) {
        try {
            dao.eliminar(codigo);
        } catch (Exception e) {
            throw new RuntimeException("Error al eliminar clase: "+ e);
        }
    }

}
