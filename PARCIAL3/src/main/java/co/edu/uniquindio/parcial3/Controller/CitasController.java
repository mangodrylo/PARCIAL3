package co.edu.uniquindio.parcial3.Controller;

import co.edu.uniquindio.parcial3.Controller.MedicosController;
import co.edu.uniquindio.parcial3.Controller.PacientesController;
import co.edu.uniquindio.parcial3.Model.Medico;
import co.edu.uniquindio.parcial3.Model.Paciente;
import co.edu.uniquindio.parcial3.Model.Cita;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class CitasController {

    @FXML
    private Button btnGuardar;

    @FXML
    private ComboBox<Medico> comboBoxMedico;

    @FXML
    private ComboBox<Paciente> comboBoxPaciente;

    @FXML
    private TableColumn<Cita, String> colFecha;

    @FXML
    private TableColumn<Cita, Medico> colMedico;

    @FXML
    private TableColumn<Cita, Paciente> colPaciente;

    @FXML
    private TableColumn<Cita, Double> colPrecio;

    @FXML
    private TableView<Cita> tableCitas;

    @FXML
    private TextField txtFecha;

    @FXML
    private TextField txtPrecio;

    private ObservableList<Cita> listaCitas = FXCollections.observableArrayList();

    @FXML
    private void initialize() {

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        txtFecha.setText(sdf.format(new Date()));
        txtFecha.setEditable(false);
        colFecha.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getFecha()).asString());
        colMedico.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getMedico()));
        colPaciente.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getPaciente()));
        colPrecio.setCellValueFactory(cellData -> new SimpleObjectProperty<>(cellData.getValue().getPrecio()));

        comboBoxMedico.setItems(MedicosController.listaMedicos);
        comboBoxPaciente.setItems(PacientesController.listaPacientes);
        tableCitas.setItems(listaCitas);
    }

    @FXML
    private void guardar() {
        String fechaTexto = txtFecha.getText();
        Medico medico = comboBoxMedico.getValue();
        Paciente paciente = comboBoxPaciente.getValue();
        double precio = 0;

        if (!fechaTexto.isEmpty() && medico != null && paciente != null && !txtPrecio.getText().isEmpty()) {
            try {
                precio = Double.parseDouble(txtPrecio.getText());
            } catch (NumberFormatException e) {
                mostrarAlerta("Error", "La cantidad debe ser un número válido", Alert.AlertType.ERROR);
                return;
            }
            if (precio <= 0) {
                mostrarAlerta("Error", "La cantidad debe ser mayor que 0", Alert.AlertType.ERROR);
                return;
            }

            Date fecha = parseFecha(fechaTexto);


            Cita cita = new Cita(fecha, medico, paciente, precio);
            listaCitas.add(cita);
            tableCitas.refresh();
            txtPrecio.clear();
            comboBoxMedico.getSelectionModel().clearSelection();
            comboBoxPaciente.getSelectionModel().clearSelection();

            mostrarAlerta("Éxito", "Cita guardada correctamente", Alert.AlertType.INFORMATION);
        } else {
            mostrarAlerta("Error", "Todos los campos deben ser completados correctamente", Alert.AlertType.ERROR);
        }
    }


    private Date parseFecha(String fechaTexto) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            return sdf.parse(fechaTexto);
        } catch (ParseException e) {
            mostrarAlerta("Error", "La fecha no tiene el formato correcto. Use yyyy-MM-dd", Alert.AlertType.ERROR);
            return null;
        }
    }

    @FXML
    private void eliminar() {
        Cita citaSeleccionado = tableCitas.getSelectionModel().getSelectedItem();
        if (citaSeleccionado == null) {
            mostrarAlerta("Error", "Debe seleccionar un médico para eliminar", Alert.AlertType.ERROR);
            return;
        }
        listaCitas.remove(citaSeleccionado);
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
