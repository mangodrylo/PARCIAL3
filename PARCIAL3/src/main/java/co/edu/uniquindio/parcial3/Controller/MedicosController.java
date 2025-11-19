package co.edu.uniquindio.parcial3.Controller;

import co.edu.uniquindio.parcial3.Model.Medico;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class MedicosController {

    @FXML
    private Button btnEliminar;

    @FXML
    private Button btnGuardar;

    @FXML
    private TableColumn<Medico, String> colCorreo;

    @FXML
    private TableColumn<Medico, String> colDocumento;

    @FXML
    private TableColumn<Medico, String> colID;

    @FXML
    private TableColumn<Medico, String> colNombre;

    @FXML
    private TableColumn<Medico, String> colTelefono;

    @FXML
    private TableView<Medico> tableMedicos;

    @FXML
    private TextField txtCorreo;

    @FXML
    private TextField txtDocumento;

    @FXML
    private TextField txtID;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtTelefono;

    public static ObservableList<Medico> listaMedicos = FXCollections.observableArrayList();

    @FXML
    private void initialize() {

        colNombre.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getNombre()).asString());
        colDocumento.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getDocumento()).asString());
        colTelefono.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getTelefono()).asString());
        colCorreo.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getCorreo()).asString());
        colID.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getId()).asString());
        tableMedicos.setItems(listaMedicos);


        btnGuardar.setOnAction(event -> guardarMedico());
        btnEliminar.setOnAction(event -> eliminarMedico());
    }

    private void guardarMedico() {
        String nombre = txtNombre.getText();
        String documento = txtDocumento.getText();
        String telefono = txtTelefono.getText();
        String id = txtID.getText();
        String correo = txtCorreo.getText();

        if (nombre.isEmpty() || documento.isEmpty() || telefono.isEmpty() || id.isEmpty() || correo.isEmpty()) {
            mostrarAlerta("Error", "Todos los campos deben ser completados correctamente", Alert.AlertType.ERROR);
            return;
        }

        Medico medico = new Medico(nombre, documento, telefono, correo, id);
        listaMedicos.add(medico);


        txtNombre.clear();
        txtDocumento.clear();
        txtTelefono.clear();
        txtID.clear();
        txtCorreo.clear();

        mostrarAlerta("Éxito", "Médico guardado correctamente", Alert.AlertType.INFORMATION);
    }

    private void eliminarMedico() {
        Medico medicoSeleccionado = tableMedicos.getSelectionModel().getSelectedItem();
        if (medicoSeleccionado == null) {
            mostrarAlerta("Error", "Debe seleccionar un médico para eliminar", Alert.AlertType.ERROR);
            return;
        }
        listaMedicos.remove(medicoSeleccionado);
        mostrarAlerta("Éxito", "Médico eliminado correctamente", Alert.AlertType.INFORMATION);
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
