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

import java.io.File;
import java.io.IOException;

public class MainGUI extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainGUI.class.getResource("main.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 900, 600);
        MainController cont =  fxmlLoader.getController();
        if (file != null) {
            try {
                cont.load(file);
            } catch (Exception e) {
                System.err.println("Failed to load the file in MainController: " + e.getMessage());

            }
        } else {
            System.out.println("Starting application without loading data from a file.");
            // Initialize or reset controller to default values if necessary
            cont.initialize();
        }

        stage.setTitle("ESPORTS TRACKER V1.0");
        Image icon = new Image("esports.png");
        stage.getIcons().add(icon);

        stage.setScene(scene);
        stage.show();


    }
    private static File file   = null;

    public static void main(String[] args) {

        //if args is greater than one
        if(args.length > 1){
            //throw error
            System.err.println("Expected one command line argument for filename to load from");
        }
        if(args.length == 1){
            //if args ==1 initializing File object and passed args in the constructor
            String fileName = args[0];
            file = new File(args[0]);
            //error checking
            if (!file.exists() || !file.canRead()) {
                System.err.println("Cannot load from the file: " + args[0] + ". The application will start without loading this file.");
                file = null; // Set file to null to indicate loading was unsuccessful
            }


        }

        launch();
    }
}