package com.example.bandischool.controller;

import com.example.bandischool.model.Clase;
import javafx.fxml.FXML;
import javafx.scene.control.*;


public class ClaseViewController {


    @FXML
    private TextField txtCodigo;
    @FXML
    private TextField txtRut;
    @FXML
    private ComboBox comboInstrumento;
    @FXML
    private ComboBox comboTipo;
    @FXML
    private ComboBox comboNivel;
    @FXML
    private CheckBox checkModalidad;
    @FXML
    private CheckBox checkSala;
    @FXML
    private TableView<Clase> tablaClases;

    @FXML
    private TableColumn<Clase, String> colCodigo;
    @FXML
    private TableColumn<Clase, String> colAlumno;
    @FXML
    private TableColumn<Clase, String> colInstrumento;
    @FXML
    private TableColumn<Clase, String> colTipoNivel;
    @FXML
    private TableColumn<Clase, Double> colCosto;
    @FXML
    private TableColumn<Clase, String> colEstado;

    @FXML
    private Label lblMensaje;

    @FXML
    private void btnIrAlumnoOnAction(){}

    @FXML
    private void btnAgregarOnAction(){}

    @FXML
    private void btnActualizarOnAction(){}

    @FXML
    private void btnEliminarOnAction(){}






}
