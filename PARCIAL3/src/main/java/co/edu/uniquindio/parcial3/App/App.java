package co.edu.uniquindio.parcial3.App;


import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;

import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start (Stage stage) throws Exception {

        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/co/edu/uniquindio/parcial3/Dashboard.fxml"));

        Scene scene = new Scene(fxmlLoader.load(), 1015, 680);

        stage.setTitle("Dashboard principal");
        stage.setScene(scene);
        stage.show();
    }


    public static void main(String[] args) {
        launch();
    }
}
