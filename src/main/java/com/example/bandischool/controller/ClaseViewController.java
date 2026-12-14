package com.example.bandischool.controller;

import com.example.bandischool.dao.AlumnoDAO;
import com.example.bandischool.dao.AlumnoDAOMySQL;
import com.example.bandischool.dao.ClaseDAO;
import com.example.bandischool.dao.ClaseDAOMySQL;
import com.example.bandischool.model.Alumno;
import com.example.bandischool.model.Clase;
import com.example.bandischool.model.ClaseAcordeon;
import com.example.bandischool.model.ClaseGuitarra;
import com.example.bandischool.repository.AlumnoRepository;
import com.example.bandischool.repository.ClaseRepository;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.StringConverter;

import java.io.IOException;
import java.sql.SQLException;


public class ClaseViewController {


    @FXML
    private TextField txtCodigo;
    @FXML
    private TextField txtHoras;
    @FXML
    private TextField txtFecha;
    @FXML
    private ComboBox<Alumno> comboAlumno;
    @FXML
    private ComboBox<String> comboInstrumento;
    @FXML
    private ComboBox<String> comboTipo;
    @FXML
    private ComboBox<String> comboNivel;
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
    private TableColumn<Clase, String> colFecha;
    @FXML
    private TableColumn<Clase, String> colHora;

    @FXML
    private Label lblMensaje;

    ClaseRepository claseRepository = new ClaseRepository();
    AlumnoRepository alumnoRepository = new AlumnoRepository();



    private void mostrarMensaje(String mensaje){
        lblMensaje.setText(mensaje);
    }

    private void cargarAlumnos() {
        comboAlumno.setConverter(new StringConverter<Alumno>() {
            @Override
            public String toString(Alumno alumno) {
                return alumno == null ? "" : alumno.getNombre();
            }

            @Override
            public Alumno fromString(String string) {
                return null;
            }
        });
        try {
            comboAlumno.getItems().setAll(alumnoRepository.listar());
        } catch (RuntimeException e) {
            mostrarMensaje("No se pudieron cargar los alumnos!.");
        }
    }


    @FXML
    public void initialize(){
        try {
            cargarAlumnos();
            comboTipo.setDisable(true);
            checkModalidad.setDisable(true);
            comboNivel.setDisable(true);
            checkSala.setDisable(true);

            comboInstrumento.setItems(FXCollections.observableArrayList("Guitarra", "Acordeón"));
            comboTipo.setItems(FXCollections.observableArrayList("Acústica", "Eléctrica"));
            comboNivel.setItems(FXCollections.observableArrayList("Inicial", "Intermedio", "Avanzado"));

            colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
            colAlumno.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getAlumno().getNombre()));
            colInstrumento.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getClass().getSimpleName()));
            colTipoNivel.setCellValueFactory(cell -> {
                Clase clase = cell.getValue();
                if (clase instanceof ClaseGuitarra g) {
                    return new SimpleStringProperty(g.getTipoGuitarra());
                } else if (clase instanceof ClaseAcordeon a) {
                    return new SimpleStringProperty(a.getNivel());
                }
                return new SimpleStringProperty("");
            });
            colCosto.setCellValueFactory(cell -> new SimpleDoubleProperty(cell.getValue().calcularCosto()).asObject());
            colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
            colFecha.setCellValueFactory(new PropertyValueFactory<>("fecha"));
            colHora.setCellValueFactory(new PropertyValueFactory<>("duracionHoras"));
            tablaClases.getItems().setAll(claseRepository.listar());

            tablaClases.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
                if (newVal != null) {
                    rellenarCampos(newVal);
                }
            });


            comboInstrumento.valueProperty().addListener((obs, valorAnterior, valorNuevo) -> {
                if (valorNuevo == null) {
                    comboTipo.setDisable(true);
                    checkModalidad.setDisable(true);
                    comboNivel.setDisable(true);
                    checkSala.setDisable(true);
                    return;
                }

                boolean guitarra = valorNuevo.equalsIgnoreCase("Guitarra");
                comboTipo.setDisable(!guitarra);
                checkModalidad.setDisable(!guitarra);
                comboNivel.setDisable(guitarra);
                checkSala.setDisable(guitarra);

                if (guitarra) {
                    comboNivel.setValue(null);
                    checkSala.setSelected(false);
                } else {
                    comboTipo.setValue(null);
                    checkModalidad.setSelected(false);
                }
            });

        } catch (Exception e) {
            throw new RuntimeException(e);
        }




    }

    @FXML
    private void btnIrAlumnoOnAction(ActionEvent event){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/bandischool/view/alumno-view.fxml"));
            Scene scene = new Scene(loader.load());
            Stage stage = new Stage();
            stage.setTitle("Registro de alumnos");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(scene);
            stage.showAndWait();
            cargarAlumnos();
        } catch (IOException e) {
            mostrarMensaje("No se pudo abrir la vista de alumnos!.");
        }
    }

    @FXML
    private void comboInstrumentoOnAction(ActionEvent event) {
        if (comboInstrumento.getValue() == null) {
            return;
        }
        boolean guitarra = comboInstrumento.getValue().equalsIgnoreCase("Guitarra");
        comboTipo.setDisable(!guitarra);
        checkModalidad.setDisable(!guitarra);
        comboNivel.setDisable(guitarra);
        checkSala.setDisable(guitarra);

        if (guitarra) {
            comboNivel.setValue(null);
            checkSala.setSelected(false);
        } else {
            comboTipo.setValue(null);
            checkModalidad.setSelected(false);
        }
    }


    @FXML
    private void btnAgregarOnAction(){
        try {
            if (comboInstrumento.getValue() == null) {
                mostrarMensaje("Seleccione un instrumento!.");
                return;
            }


            if (comboAlumno.getValue() == null) {
                mostrarMensaje("Seleccione un alumno!.");
                return;
            }

            if (txtCodigo.getText() == null || txtCodigo.getText().trim().isEmpty()) {
                mostrarMensaje("Ingrese el código de la clase!.");
                return;
            }
            if (txtFecha.getText() == null || txtFecha.getText().trim().isEmpty()) {
                mostrarMensaje("Ingrese la fecha de la clase!.");
                return;
            }
            if (txtHoras.getText() == null || txtHoras.getText().trim().isEmpty()) {
                mostrarMensaje("Ingrese las horas de clase!.");
                return;
            }

            int horas = Integer.parseInt(txtHoras.getText());

            if (comboInstrumento.getValue().equalsIgnoreCase("Guitarra") && comboTipo.getValue() == null) {
                mostrarMensaje("Seleccione el tipo de guitarra!.");
                return;
            }
            if (!comboInstrumento.getValue().equalsIgnoreCase("Guitarra") && comboNivel.getValue() == null) {
                mostrarMensaje("Seleccione el nivel de acordeón!.");
                return;
            }

            Clase nueva;

            if (comboInstrumento.getValue().equalsIgnoreCase("Guitarra")){
                nueva = new ClaseGuitarra(
                        txtCodigo.getText(),
                        comboAlumno.getValue(),
                        txtFecha.getText(),
                        horas,
                        "Agendada",
                        comboTipo.getValue(),
                        checkModalidad.isSelected()
                );
            } else {
                nueva = new ClaseAcordeon(
                        txtCodigo.getText(),
                        comboAlumno.getValue(),
                        txtFecha.getText(),
                        horas,
                        "Agendada",
                        comboNivel.getValue(),
                        checkSala.isSelected()
                );
            }
            if (!"Realizada".equalsIgnoreCase(nueva.getEstado())) {
                boolean esGuitarra = nueva instanceof ClaseGuitarra;
                int limite = esGuitarra ? 6 : 4;
                String tipoNombre = esGuitarra ? "Guitarra" : "Acordeón";
                int cantidadActiva = 0;

                for (Clase c : claseRepository.listar()) {
                    if ("Realizada".equalsIgnoreCase(c.getEstado())) {
                        continue;
                    }
                    if (esGuitarra && c instanceof ClaseGuitarra) {
                        cantidadActiva++;
                    } else if (!esGuitarra && c instanceof ClaseAcordeon) {
                        cantidadActiva++;
                    }
                }

                if (cantidadActiva >= limite) {
                    mostrarMensaje("No se puede registrar la clase: capacidad máxima de "
                            + limite + " clases de " + tipoNombre
                            + " alcanzada (sin contar las realizadas).");
                    return;
                }
            }

            claseRepository.insertar(nueva);
            tablaClases.getItems().setAll(claseRepository.listar());
            //tablaClases.setItems(FXCollections.observableList(claseRepository.listar()));
            mostrarMensaje("Clase agregada correctamente!.");

        } catch (NumberFormatException e) {
            mostrarMensaje("Ingrese un número válido en horas!.");
        } catch (IllegalArgumentException e) {
            mostrarMensaje(e.getMessage());
        } catch (Exception e) {
            mostrarMensaje(e.getMessage());
        }

    }


    @FXML
    private void btnActualizarOnAction(){
        Clase seleccionada = tablaClases.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarMensaje("Seleccione una clase de la tabla!.");
            return;
        }

        try {
            int horas = Integer.parseInt(txtHoras.getText());
            Alumno alumnoElegido = comboAlumno.getValue() != null
                    ? comboAlumno.getValue()
                    : seleccionada.getAlumno();

            String instrumento = comboInstrumento.getValue() != null
                    ? comboInstrumento.getValue()
                    : (seleccionada instanceof ClaseGuitarra ? "Guitarra" : "Acordeón");

            Clase actualizada;
            if (instrumento.equalsIgnoreCase("Guitarra")) {
                String tipo = comboTipo.getValue() != null
                        ? comboTipo.getValue()
                        : (seleccionada instanceof ClaseGuitarra g ? g.getTipoGuitarra() : null);

                actualizada = new ClaseGuitarra(
                        seleccionada.getCodigo(),
                        alumnoElegido,
                        txtFecha.getText(),
                        horas,
                        seleccionada.getEstado(),
                        tipo,
                        checkModalidad.isSelected()
                );
            } else {
                String nivel = comboNivel.getValue() != null
                        ? comboNivel.getValue()
                        : (seleccionada instanceof ClaseAcordeon a ? a.getNivel() : null);

                actualizada = new ClaseAcordeon(
                        seleccionada.getCodigo(),
                        alumnoElegido,
                        txtFecha.getText(),
                        horas,
                        seleccionada.getEstado(),
                        nivel,
                        checkSala.isSelected()
                );
            }

            claseRepository.actualizar(actualizada);
            tablaClases.getItems().setAll(claseRepository.listar());
            mostrarMensaje("Clase actualizada correctamente!.");
        } catch (NumberFormatException e) {
            mostrarMensaje("Ingrese un número válido en horas!.");
        } catch (IllegalArgumentException e) {
            mostrarMensaje(e.getMessage());
        } catch (Exception e) {
            mostrarMensaje("Error al actualizar la clase!.");
        }
    }


    @FXML
    private void btnEliminarOnAction(){
        Clase seleccionada = tablaClases.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarMensaje("Seleccione una clase de la tabla!.");
            return;
        }

        try {
            claseRepository.eliminar(seleccionada.getCodigo());
            tablaClases.getItems().setAll(claseRepository.listar());
            mostrarMensaje("Clase eliminada correctamente!.");
        } catch (Exception e) {
            mostrarMensaje("Error al eliminar la clase!.");
        }
    }

    private void rellenarCampos(Clase clase) {
        txtCodigo.setText(clase.getCodigo());
        comboAlumno.setValue(clase.getAlumno());
        txtFecha.setText(clase.getFecha());
        txtHoras.setText(String.valueOf(clase.getDuracionHoras()));

        if (clase instanceof ClaseGuitarra guitarra) {
            comboInstrumento.setValue("Guitarra");
            comboTipo.setValue(guitarra.getTipoGuitarra());
            checkModalidad.setSelected(guitarra.isModalidad());
            comboNivel.setValue(null);
            checkSala.setSelected(false);
        } else if (clase instanceof ClaseAcordeon acordeon) {
            comboInstrumento.setValue("Acordeón");
            comboNivel.setValue(acordeon.getNivel());
            checkSala.setSelected(acordeon.isSalaPractica());
            comboTipo.setValue(null);
            checkModalidad.setSelected(false);
        }
    }



}
