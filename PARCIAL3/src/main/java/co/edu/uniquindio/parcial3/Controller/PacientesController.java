package co.edu.uniquindio.parcial3.Controller;

import co.edu.uniquindio.parcial3.Model.Paciente;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class PacientesController {

    @FXML
    private Button btnEliminar;

    @FXML
    private Button btnGuardar;

    @FXML
    private TableColumn<Paciente, String> colNombre;

    @FXML
    private TableColumn<Paciente, String> colDocumento;

    @FXML
    private TableColumn<Paciente, String> colTelefono;

    @FXML
    private TableColumn<Paciente, String> colCorreo;

    @FXML
    private TableView<Paciente> tablePacientes;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtCorreo;

    @FXML
    private TextField txtDocumento;

    @FXML
    private TextField txtTelefono;

    public static ObservableList<Paciente> listaPacientes = FXCollections.observableArrayList();

    @FXML
    private void initialize() {

        colNombre.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getNombre()).asString());
        colDocumento.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getDocumento()).asString());
        colTelefono.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getTelefono()).asString());
        colCorreo.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getCorreo()).asString());

        tablePacientes.setItems(listaPacientes);

        btnGuardar.setOnAction(event -> guardarPaciente());
        btnEliminar.setOnAction(event -> eliminarPaciente());
    }

    private void guardarPaciente() {
        String nombre = txtNombre.getText();
        String documento = txtDocumento.getText();
        String telefono = txtTelefono.getText();
        String correo = txtCorreo.getText();


        if (nombre.isEmpty() || documento.isEmpty() || telefono.isEmpty() || correo.isEmpty()) {
            mostrarAlerta("Error", "Todos los campos deben ser completados correctamente", Alert.AlertType.ERROR);
            return;
        }

        Paciente paciente = new Paciente(nombre, documento, telefono, correo);
        listaPacientes.add(paciente);

        txtNombre.clear();
        txtDocumento.clear();
        txtTelefono.clear();
        txtCorreo.clear();

        mostrarAlerta("Éxito", "Paciente guardado correctamente", Alert.AlertType.INFORMATION);
    }

    private void eliminarPaciente() {
        Paciente pacienteSeleccionado = tablePacientes.getSelectionModel().getSelectedItem();

        if (pacienteSeleccionado == null) {
            mostrarAlerta("Error", "Debe seleccionar un paciente para eliminar", Alert.AlertType.ERROR);
            return;
        }

        listaPacientes.remove(pacienteSeleccionado);

        mostrarAlerta("Éxito", "Paciente eliminado correctamente", Alert.AlertType.INFORMATION);
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
