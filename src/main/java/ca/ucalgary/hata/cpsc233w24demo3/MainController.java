package ca.ucalgary.hata.cpsc233w24demo3;

import ca.ucalgary.hata.cpsc233w24demo3.util.FileLoader;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.util.Optional;


public class MainController {

    private static Data data;

    public Button gameAndPlayerButton;
    public Button gameOnlyButton;
    public Button playerOnlyButton;
    public Button searchPlayerInfoButton;
    public Button removePlayerButton;
    public Button topPlayersButton;
    public Button filterGameVersionButton;
    public Button filterPlatformButton;
    public Button filterPlayerIDButton;
    public Button clearAllDataButton;
    public BorderPane MenuPage;
    public Label outputLabel;
    @FXML
    private CheckBox consoleCheckBox;

    @FXML
    private Label gameLabel;

    @FXML
    private TextField gameNameTextField;

    @FXML
    private TextField gameVersionTextField;

    @FXML
    private CheckBox pcCheckBox;

    @FXML
    private TextField playerIDTextField;

    @FXML
    private Label playerLabel;

    @FXML
    private TextField playerNameTextField;

    @FXML
    private TextField playerRankTextField;

    @FXML
    private CheckBox ps5CheckBox;

    @FXML
    private RadioButton recordRadioButton;

    @FXML
    private CheckBox xboxCheckBox;



    @FXML
    void about(ActionEvent event) {
        // Create an alert of type INFORMATION
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        // Set the header text
        alert.setHeaderText("Message");
        // Set the title
        alert.setTitle("About");
        // Set the content text with information about the application
        alert.setContentText(" Demo 3 of the E-SPORTS TRACKER\n Tutorial 14(All three of us)\n John Vu 30204314\n Hamza Ata 30227411\n Martin Van 10130563\n");

        // Show alert and wait for the user's response
        Optional<ButtonType> result = alert.showAndWait();

        // Initialize default button type as CANCEL
        ButtonType button = ButtonType.CANCEL;
    }

    @FXML
    void addRecord(ActionEvent event) {

    }

    @FXML
    void clearAllData(ActionEvent event) {
    }

    /**
     * Close the application
     *
     */
    @FXML
    void close(ActionEvent event) {
        Platform.exit();
    }

    @FXML
    void filterGameVersion(ActionEvent event) {

    }

    @FXML
    void filterPlatform(ActionEvent event) {

    }

    @FXML
    void filterPlayerID(ActionEvent event) {

    }

    @FXML
    void gameAndPlayer(ActionEvent event) {

    }

    @FXML
    void gameOnly(ActionEvent event) {

    }

    void load(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Load a File");
        fileChooser.setInitialDirectory(new File("."));
        fileChooser.setInitialFileName("data.csv");
        File file = fileChooser.showOpenDialog(new Stage());
        load(file);
    }

    @FXML
    private void load(File file) {
        outputLabel.setTextFill(Color.BLACK);
        outputLabel.setText("");
        Data data = FileLoader.load(file);
        if(data == null){
            outputLabel.setTextFill(Color.RED);
            outputLabel.setText("Failed to load data from file: " + file.getName());
        }else {
            outputLabel.setTextFill(Color.GREEN);
            outputLabel.setText("Data loaded successfully: " + file.getName());
            MainController.data = data;
        }


    }

    @FXML
    void playerOnly(ActionEvent event) {

    }

    @FXML
    void removePlayerInfo(ActionEvent event) {

    }

    @FXML
    void save(ActionEvent event) {

    }

    @FXML
    void searchPlayerInfo(ActionEvent event) {

    }

    @FXML
    void topPlayersCertainGame(ActionEvent event) {

    }

}
