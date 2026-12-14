package com.example.bandischool.controller;

import com.example.bandischool.dao.AlumnoDAO;
import com.example.bandischool.dao.AlumnoDAOMySQL;
import com.example.bandischool.model.Alumno;
import com.example.bandischool.repository.AlumnoRepository;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import java.sql.SQLException;

public class AlumnoViewController {

    AlumnoRepository dao = new AlumnoRepository();


    @FXML
    private Label lblMensaje;

    @FXML
    private TextField txtRut;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtTelefono;

    @FXML
    private TableView <Alumno>tableAlumno;

    @FXML
    private TableColumn<Alumno , String>colRut;
    @FXML
    private TableColumn<Alumno , String>colNombre;
    @FXML
    private TableColumn<Alumno , String>colTelefono;

    @FXML
    private void initialize(){
        colRut.setCellValueFactory(new PropertyValueFactory<>("rut"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));

        tableAlumno.setPlaceholder(new Label("No hay alumnos para mostrar."));

        limpiarF();
        cargarTabla();

    }

    @FXML
    private void btnVolverOnAction(ActionEvent event){
        Stage stageAlumno = (Stage) ((Node)event.getSource()).getScene().getWindow();
        stageAlumno.close();

    }

    @FXML
    private void btnAgregarOnAction(){
        try {
            Alumno alumno = crearF();
            if (existeRut(alumno.getRut(),null)){
                mostrarMensaje("Ya existe un alumno con el Rut " + alumno.getRut() + "," , true);
                return;
            }
            dao.insertar(alumno);
            cargarTabla();
            limpiarF();
            mostrarMensaje("Alumno " + alumno.getNombre() + " agregado correctamente.", false);

        }catch (IllegalArgumentException e) {
            mostrarMensaje(e.getMessage(), true);
        } catch (Exception e) {
            throw new RuntimeException("Error al agregar: " + e.getMessage(), e);
        }

    }
    @FXML
    private void btnActualizarOnAction(ActionEvent event){
        Alumno seleccionado = tableAlumno.getSelectionModel().getSelectedItem();
        if (seleccionado == null){
            mostrarMensaje("Seleccione un alumno para actualizar",true);
            return;
        }
        try {
            Alumno datos = crearF();
            if (existeRut(datos.getRut(),seleccionado)){
                mostrarMensaje("Ya existe un Alumno con el RUT " + datos.getRut()+".", true);
                return;
            }
            seleccionado.setRut(datos.getRut());
            seleccionado.setNombre(datos.getNombre());
            seleccionado.setTelefono(datos.getTelefono());
            dao.actualizar(seleccionado);
            cargarTabla();
            limpiarF();
            mostrarMensaje("Alumno actualizado ", false);
        } catch (IllegalArgumentException e) {
            mostrarMensaje(e.getMessage(), true);
        } catch (Exception e) {
            throw new RuntimeException("Error al actualizar: " + e.getMessage(), e);
        }

    }
    @FXML
    private void btnEliminarOnAction(ActionEvent event){
        try {
            Alumno seleccionado = tableAlumno.getSelectionModel().getSelectedItem();
            if (seleccionado == null){
                mostrarMensaje("Seleccione un alumno de la tabla para eliminar.",true);
                return;
            }
            dao.eliminar(seleccionado.getRut());
            cargarTabla();
            limpiarF();
            mostrarMensaje("Alumno " + seleccionado.getNombre() + " eliminado correctamente.", false);

        } catch (Exception e) {
            throw new RuntimeException("Error al eliminar Alumno"+e);
        }



    }


   private void cargarTabla(){
        try {
            tableAlumno.setItems(FXCollections.observableList(dao.listar()));

        } catch (Exception e) {
            throw new RuntimeException("Error al cargar tabla "+ e.getMessage(),e);
        }

   }

    private Alumno crearF(){
        String rut = txtRut.getText()== null ? "": txtRut.getText().trim();
        String nombre = txtNombre.getText()== null ? "": txtNombre.getText().trim();
        String telefono = txtTelefono.getText()== null ? "": txtTelefono.getText().trim();

        if (rut.isEmpty()){
            throw new IllegalArgumentException("El RUT es obligatorio");
        }
        if (nombre.isEmpty()){
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (telefono.isEmpty()){
            throw new IllegalArgumentException("El telefono es obligatorio");
        }
        if (!telefono.matches("^(\\+56\\s?)?9\\s?\\d{4}\\s?\\d{4}$")){
            throw new IllegalArgumentException("Telefono: use 9 1234 5678 o +56 9 1234 5678");
        }
        return new Alumno(rut,nombre,telefono);
    }

    private boolean existeRut(String rut, Alumno excepcion){
        try {
            for (Alumno a : dao.listar()){
                if (!a.getRut().equalsIgnoreCase(rut)){
                    continue;
                }
                if (excepcion != null && a.getRut().equalsIgnoreCase(excepcion.getRut())){
                    continue;
                }
                return true;
            }
            return false;

        } catch (Exception e) {
            throw new RuntimeException("Error al verificar rut " + e);
        }
    }


    private void limpiarF(){
        txtRut.clear();
        txtNombre.clear();
        txtTelefono.clear();
        tableAlumno.getSelectionModel().clearSelection();
        txtRut.requestFocus();

    }

    private void mostrarMensaje(String mensaje , boolean esError ){
        if (esError){
            lblMensaje.setStyle("-fx-background-color: #E1C49C; -fx-text-fill: #8A1F1F; -fx-padding: 8 10 9 10 ;");
        }else {
            lblMensaje.setStyle("-fx-background-color: #E1C49C; -fx-text-fill: #1E4620; -fx-padding: 8 10 9 10 ;");
        }
        lblMensaje.setText(mensaje);
    }




}
