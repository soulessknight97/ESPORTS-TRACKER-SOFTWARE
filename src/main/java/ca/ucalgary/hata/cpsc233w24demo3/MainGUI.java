package ca.ucalgary.hata.cpsc233w24demo3;
/**
 * Demo 3 GUI of the E-SPORTS TRACKER
 * Tutorial 14(All three of us)
 * John Vu 30204314
 * Hamza Ata 30227411
 * Martin Van 10130563
 */

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;

public class MainGUI extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainGUI.class.getResource("main.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 900, 600);
        stage.setTitle("ESPORTS TRACKER V1.0");
        Image icon = new Image("esports.png");
        stage.getIcons().add(icon);

        stage.setScene(scene);
        stage.show();


    }

    public static void main(String[] args) {

        launch();
    }
}