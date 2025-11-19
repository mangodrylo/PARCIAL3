package co.edu.uniquindio.parcial3.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class DashboardController {

    @FXML
    private AnchorPane layout;
    @FXML
    private Button btnCitas;

    @FXML
    private Button btnMedicos;

    @FXML
    private Button btnPacientes;

    @FXML
    void irACitas(ActionEvent event) {
        cargarVista("/co/edu/uniquindio/parcial3/Citas.fxml");
    }

    @FXML
    void irAMedicos(ActionEvent event) {
        cargarVista("/co/edu/uniquindio/parcial3/Medicos.fxml");
    }

    @FXML
    void irAPacientes(ActionEvent event) {
        cargarVista("/co/edu/uniquindio/parcial3/Pacientes.fxml");
    }

    private void cargarVista(String fxmlPath) {
        try {
            AnchorPane nuevaVista = FXMLLoader.load(getClass().getResource(fxmlPath));
            layout.getChildren().setAll(nuevaVista);
        } catch (IOException e) {
            mostrarAlerta("Error", "No se pudo cargar la vista", Alert.AlertType.ERROR);
            e.printStackTrace();
        }
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}

