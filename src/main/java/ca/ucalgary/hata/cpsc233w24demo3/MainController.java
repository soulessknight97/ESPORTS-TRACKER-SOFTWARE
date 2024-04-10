package ca.ucalgary.hata.cpsc233w24demo3;
/**
 * Demo 3 GUI of the E-SPORTS TRACKER
 * Tutorial 14(All three of us)
 * John Vu 30204314
 * Hamza Ata 30227411
 * Martin Van 10130563
 */

import ca.ucalgary.hata.cpsc233w24demo3.comparators.GameAndPlayerComparator;
import ca.ucalgary.hata.cpsc233w24demo3.comparators.GameComparator;
import ca.ucalgary.hata.cpsc233w24demo3.comparators.GamePlayerCountComparator;
import ca.ucalgary.hata.cpsc233w24demo3.comparators.PlayerComparator;
import ca.ucalgary.hata.cpsc233w24demo3.objects.Game;
import ca.ucalgary.hata.cpsc233w24demo3.objects.GameAndPlayer;
import ca.ucalgary.hata.cpsc233w24demo3.objects.Player;
import ca.ucalgary.hata.cpsc233w24demo3.util.FileLoader;
import ca.ucalgary.hata.cpsc233w24demo3.util.FileSaver;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.util.*;


/**
     * Load a file
     *
     * Johnathan Hudson
     */
public class MainController {

    public Button viewPlayerRankingsButton;
    public Button updatePlayerInformationButton;
    private Data data;
    private File loadFile;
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
    public Button addRecordButton;
    public Label displayRecords;

    @FXML
    private CheckBox consoleCheckBox;
    @FXML
    private static Label RecordLabel;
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
    private RadioButton playerRecordRadioButton;

    @FXML
    private CheckBox xboxCheckBox;


    ///FORMATTING VARIABLES

    //Formating variables set as static FINAL GAME_NAME_FORMAT is used for spacing (used in gameplayer list)
    private static final String GAME_NAME_FORMAT = "%-15s%-15s%-15s%-15s%-15s%-15s%-15s%-15s";
    //Game Header uses GAME_NAME_FORMAT to do indentation for the Headings (used in gameplayer list)
    private static final String GAME_HEADER = String.format(GAME_NAME_FORMAT, "Game Name", "Platform", "Platform type", "Version", "Player Name", "Player Record", "Player ID", "Player Rank");
    //used in gameOnlyList
    private static final String GAME_ONLY_NAME_FORMAT = "%-15s%-15s%-15s%-15s";
    //used in gameOnlyList
    private static final String GAME_ONLY_HEADER = String.format(GAME_ONLY_NAME_FORMAT, "Game Name", "Platform", "Platform type", "Version");
    //used in playerOnly list
    private static final String PLAYER_ONLY_NAME_FORMAT = "%-15s%-15s%-15s%-15s";
    //used in playerOnly list
    private static final String PLAYER_ONLY_HEADER = String.format(PLAYER_ONLY_NAME_FORMAT, "Player Name", "Player Record", "Player ID", "Player Rank");

    // creates a "---------------" based on the length of the headings of the header used in gameplayerlist
    private static String GAME_SEP = "";


    static {
        for (int i = 0; i < GAME_HEADER.length(); i++) {
            GAME_SEP += "-";
        }
    }

    // creates a "---------------" based on the length of the headings of the header used in gameonlylist
    private static String GAME_ONLY_SEP = "";

    static {
        for (int i = 0; i < GAME_ONLY_HEADER.length(); i++) {
            GAME_ONLY_SEP += "-";
        }
    }

    // creates a "---------------" based on the length of the headings of the header used in playeronlylist
    private static String PLAYER_ONLY_SEP = "";

    static {

        for (int i = 0; i < PLAYER_ONLY_HEADER.length(); i++) {
            PLAYER_ONLY_SEP += "-";
        }
    }

    @FXML
    public void initialize () {
        data = new Data();

        // Add a listener to the pcCheckBox
        pcCheckBox.selectedProperty().addListener((observable, oldValue, newValue) -> {
            greyOutCheckBoxes();
        });

        // Call the method once to set the initial state
        greyOutCheckBoxes();
    }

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


    /**
     * This function is takes multiple inputs from textFields, radio buttons and check boxes and stores a new record
     * */
    @FXML
    public void addRecord() {
        try {
            boolean doIT;
            //initializing the variables to be used in the method
            String gameName = null;
            double gameVersion = 0;
            String playerName;
            boolean playerRecord;
            String playerID = null;
            int playerRank = 0;

            // adding error checking for empty fields.
            if(gameNameTextField.getText().isEmpty()){
                //if the game name field is empty, display an error message
                outputLabel.setTextFill(Color.RED);
                outputLabel.setText("Game name field is empty");
                return;
            }
            //if the game name field is not empty, store the game name
            else {
                try {
                    gameName = gameNameTextField.getText();
                    //if the game name is not a string, display an error message
                } catch (Exception e) {
                    outputLabel.setTextFill(Color.RED);
                    outputLabel.setText("Enter a valid game name");
                }
            }
            //if the pc checkbox is not selected and the console checkbox is not selected, display an error message
            String gamePlatform = null;
            //if the pc checkbox is selected, store the game platform as PC
            if(pcCheckBox.isSelected() == false && consoleCheckBox.isSelected() == false){
                //if the pc checkbox is not selected and the console checkbox is not selected, display an error message
                outputLabel.setTextFill(Color.RED);
                outputLabel.setText("Please select at least one of the following game platform (PC or Console).");
                return;
            }
            //if the pc checkbox is selected and the console checkbox is selected, display an error message
            else if (pcCheckBox.isSelected() == true && consoleCheckBox.isSelected() == true){
                outputLabel.setTextFill(Color.RED);
                outputLabel.setText("Please select only one of the following either PC or Console");
                return;
            }else{
                //if the pc checkbox is selected, store the game platform as PC
                if (pcCheckBox.isSelected()) {
                    gamePlatform = "PC";
                    //if the console checkbox is selected, store the game platform as Console
                } else if (consoleCheckBox.isSelected()) {
                    gamePlatform = "Console";
                }
            }
            //initialize the game platform type as 0
            int gamePlatformType = 0;

            //if the game platform is console, check if the xbox checkbox is selected and the ps5 checkbox is selected
          if(gamePlatform.equals("Console")) {
                if (xboxCheckBox.isSelected() == false && ps5CheckBox.isSelected() == false) {
                    //if the xbox checkbox is not selected and the ps5 checkbox is not selected, display an error message
                    outputLabel.setTextFill(Color.RED);
                    outputLabel.setText("Please select at least one of the following game platforms (Xbox or PS5).");
                    return;
                    //if the xbox checkbox is selected and the ps5 checkbox is selected, display an error message
                } else if (xboxCheckBox.isSelected() == true && ps5CheckBox.isSelected() == true) {
                    outputLabel.setTextFill(Color.RED);
                    outputLabel.setText("Please select only one of the following either Xbox or PS5.");
                    return;
                    //if the xbox checkbox is selected, store the game platform type as 1
                } else {
                    if (xboxCheckBox.isSelected()) {
                        gamePlatformType = 1;
                    } else if (ps5CheckBox.isSelected()) {
                        gamePlatformType = 2;
                    }
                }
            }
            //if the game version text field is empty, display an error message
            if(gameVersionTextField.getText().isEmpty()){
                outputLabel.setTextFill(Color.RED);
                outputLabel.setText("Please enter a game version. ");
                return;
            }else {
                try {
                    gameVersion = Double.parseDouble(gameVersionTextField.getText());
                } catch (NumberFormatException e) {
                    //if the game version is not a number, display an error message
                    outputLabel.setTextFill(Color.RED);
                    outputLabel.setText("Please enter a valid input for game version. ");
                }
            }
            if(playerNameTextField.getText().isEmpty()){
                //if the player name field is empty, display an error message
                outputLabel.setTextFill(Color.RED);
                outputLabel.setText("Please enter a player name.");
                return;
            }else {
                //if the player name field is not empty, store the player name
                playerName = playerNameTextField.getText();
            }
            //if the player record radio button is not selected
            playerRecord = playerRecordRadioButton.isSelected();
            //if the player record radio button is not selected, display an error message
            if(playerIDTextField.getText().isEmpty()){
                outputLabel.setTextFill(Color.RED);
                outputLabel.setText("Please enter a player ID.");
                return;
                //if the player ID field is not empty, store the player ID
            }else if(playerIDTextField.getText().length() != 5){
                outputLabel.setTextFill(Color.RED);
                outputLabel.setText("Player ID can only be 5 digits long.");
                return;

            }else {
                try {
                    //trim the player ID
                    playerID = playerIDTextField.getText().trim();
                    //if the player ID is not a number, display an error message
                } catch (Exception e) {
                    outputLabel.setTextFill(Color.RED);
                    outputLabel.setText("Please enter a valid player ID.");
                }
            }
            //if the player rank field is empty, display an error message
            if (playerRankTextField.getText().isEmpty()){
                outputLabel.setTextFill(Color.RED);
                outputLabel.setText("Please enter the player's rank.");
                return;
                //if the player rank field is not empty, store the player rank
            }else if (Integer.parseInt(playerRankTextField.getText()) <= 0){
                outputLabel.setTextFill(Color.RED);
                outputLabel.setText("Player's rank cannot be 0 or less.");
                return;
            }else {
                try {
                    //parse the player rank so that it is an integer
                    playerRank = Integer.parseInt(playerRankTextField.getText());
                    //if the player rank is not a number, display an error message
                } catch (NumberFormatException e) {
                    outputLabel.setTextFill(Color.RED);
                    outputLabel.setText("Please enter a valid player's rank");
                }
            }
            //store the new game
            doIT = data.StoreNewGame(gameName, gamePlatform, gamePlatformType, gameVersion, playerName, playerRecord, playerID, playerRank);
            //if the game is stored, display a message
            if (doIT == true) {
                outputLabel.setText("Stored a new game.");
                //clear the text fields
                gameNameTextField.clear();
                //turn off the checkboxes
                pcCheckBox.setSelected(false);
                consoleCheckBox.setSelected(false);
                xboxCheckBox.setSelected(false);
                ps5CheckBox.setSelected(false);
                //clear the text fields
                gameVersionTextField.clear();
                playerNameTextField.clear();
                playerRecordRadioButton.setSelected(false);
                playerIDTextField.clear();
                playerRankTextField.clear();
            //if the game is not stored, display an error message
            } else if (doIT == false) {
                outputLabel.setText("Could not add the game to the record due to duplication.");
                gameNameTextField.clear();
                //turn off the checkboxes
                pcCheckBox.setSelected(false);
                consoleCheckBox.setSelected(false);
                xboxCheckBox.setSelected(false);
                ps5CheckBox.setSelected(false);
                //clear the text fields
                gameVersionTextField.clear();
                playerNameTextField.clear();
                playerRecordRadioButton.setSelected(false);
                playerIDTextField.clear();
                playerRankTextField.clear();
            }
            //if there is an exception, display an error message
        } catch (Exception e) {
            outputLabel.setText("One or more invalid entries");
        }
    }
    //this method is used disable the checkboxes when the pc checkbox is selected
    private void greyOutCheckBoxes() {
        //if the pc checkbox is selected
        if (pcCheckBox.isSelected()) {
            //disable the console checkbox
            xboxCheckBox.setDisable(true);
            ps5CheckBox.setDisable(true);
        } else {
            //if not enable xbox and ps5 checkboxes
            xboxCheckBox.setDisable(false);
            ps5CheckBox.setDisable(false);

        }
    }



    /**
     * Action event for the clearAllDataButton
     * pop up a confirmation dialog to confirm if the user wants to clear all data
     * if the user clicks OK, clear all data
     * if the user clicks CANCEL, do nothing
     * calls on the private method clearAllData() to clear all data
     */

    @FXML
    void clearAllData(ActionEvent event) {
        // Create a confirmation dialog alert
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        // Set the title, header text, and content text of the dialog
        alert.setTitle("Confirmation Dialog");
        alert.setHeaderText("Clear All Data");
        alert.setContentText("Would you like to clear all data?");

        // Show the dialog and wait for user's response
        Optional<ButtonType> result = alert.showAndWait();

        // If the user clicked OK
        if (result.isPresent() && result.get() == ButtonType.OK) {
            clearAllData();
            outputLabel.setTextFill(Color.GREEN);
            outputLabel.setText("Data Cleared");
        } else {
            // User chose CANCEL or closed the dialog
            outputLabel.setTextFill(Color.RED);
            outputLabel.setText("Data Not Cleared");
        }
    }

        private void clearAllData() {
            //Goes to the clearData() in data.class which clears all data stored in ArrayLists/HM/HS
            data.clearData();
            System.out.println("Your data has now been cleared");
        }

    /**
     * Close the application
     * creates a confirmation dialog alert to confirm if the user wants to quit the application
     * if the user clicks OK, close the application
     * @param event
     */
    @FXML
    void close(ActionEvent event) {
        // Create a confirmation dialog alert to ensure that the user really wants to quit the application
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmation"); // Title of the confirmation dialog
        alert.setHeaderText("Are you sure you want to quit the application?"); // The main text to prompt the user
        alert.setContentText("Any unsaved changes will be lost."); // Additional details

        // Display alert and wait for the user's response
        Optional<ButtonType> result = alert.showAndWait();
        // Check if user pressed the "OK" button, if so, proceed to close the application
        if (result.isPresent() && result.get() == ButtonType.OK) {
            Platform.exit(); // Close the application
        }

    }




    @FXML
    // This method is called when the "Enable Filter" button is clicked
    public void enableVersionFilter() {
        // Disable all other fields
        gameNameTextField.setDisable(true);
        playerNameTextField.setDisable(true);
        playerRecordRadioButton.setDisable(true);
        playerIDTextField.setDisable(true);
        playerRankTextField.setDisable(true);
        pcCheckBox.setDisable(true);
        consoleCheckBox.setDisable(true);
        xboxCheckBox.setDisable(true);
        ps5CheckBox.setDisable(true);
        // Enable the gameVersionTextField
        gameVersionTextField.setDisable(false);
    }




    /**
     * is an action event for the filterGameVersionButton
     * used to filter info by game version
     * uses string builder to display the records
     * catches exceptions and displays error messages
     */
    @FXML
    void filterGameVersion(ActionEvent event) {
        try {
            // Create a dialog for game version
            TextInputDialog gameVersionDialog = new TextInputDialog();
            gameVersionDialog.setTitle("Search for Game Version");
            gameVersionDialog.setHeaderText("Please enter the game version you want to search:");
            // Show the dialog and wait for the user's response
            Optional<String> gameVersionResult = gameVersionDialog.showAndWait();

            if (gameVersionResult.isPresent()) {
                // Parse the input to double
                double gameVersion = Double.parseDouble(gameVersionResult.get());
                boolean isGameFound = false;
                StringBuilder sb = new StringBuilder();
                sb.append(GAME_HEADER);
                sb.append("\n");
                sb.append(GAME_SEP);
                sb.append("\n");

                // Loop through to see if any game version matches
                for (GameAndPlayer gameAndPlayer : data.getGameAndPlayerList()) {
                    if (gameAndPlayer.getGame().getGameVersion() == gameVersion) {
                        // Append the details of the matching game version
                        sb.append(String.format(GAME_NAME_FORMAT, gameAndPlayer.getGame().getGameName(), gameAndPlayer.getGame().getGamePlatform(), gameAndPlayer.getGame().getGamePlatformType(), gameAndPlayer.getGame().getGameVersion(), gameAndPlayer.getPlayer().getPlayerName(), gameAndPlayer.getPlayer().isPlayerRecord(), gameAndPlayer.getPlayer().getPlayerID(), gameAndPlayer.getPlayer().getPlayerRank()));
                        sb.append("\n");
                        isGameFound = true;
                    }
                }

                // Set the text of displayRecords to the StringBuilder's content
                if (isGameFound) {
                    displayRecords.setText(sb.toString());
                } else {
                    outputLabel.setTextFill(Color.RED);
                    outputLabel.setText("No game found with version " + gameVersionResult.get());
                }
            }
        } catch (NumberFormatException e) {
            outputLabel.setTextFill(Color.RED);
            outputLabel.setText("Invalid input. Please enter a valid number.");
        } catch (Exception e) {
            outputLabel.setTextFill(Color.RED);
            outputLabel.setText("An error occurred while processing the request.");
        }
    }





    /**
         * is an action event for the filterPlatformButton
         * used to filter info by platform
         * uses string builder to display the records
         * catches exceptions and displays error messages
         */
    @FXML
    void filterPlatform(ActionEvent event) {
        try {
            // creating a dialogue with radio buttons for PC and console
            Dialog<ButtonType> platformDialog = new Dialog<>();
            platformDialog.setTitle("Select Game Platform");
            platformDialog.setHeaderText("Please select the game platform:");

            // initializing radio buttons
            RadioButton pcRadioButton = new RadioButton("PC");
            RadioButton consoleRadioButton = new RadioButton("Console");

            // adding it to a toggle group so one can be selected at a time
            ToggleGroup platformGroup = new ToggleGroup();
            pcRadioButton.setToggleGroup(platformGroup);
            consoleRadioButton.setToggleGroup(platformGroup);

            // adding the initialized radio buttons to the dialougue
            VBox radioButtonsBox = new VBox(10, pcRadioButton, consoleRadioButton);
            platformDialog.getDialogPane().setContent(radioButtonsBox);
            platformDialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

            // show dialogue and wait until user selects one of the following options
            Optional<ButtonType> platformResult = platformDialog.showAndWait();

            if (platformResult.isPresent() && platformResult.get() == ButtonType.OK) {
                // if pc radio button is selected
                if (pcRadioButton.isSelected()) {
                    // display results for PC by calling filter and display results (helper function)
                    filterAndDisplayResultsPlatform("PC");
                } else if (consoleRadioButton.isSelected()) {
                    // Create a dialog with check boxes for Xbox and PS5
                    Dialog<ButtonType> consoleDialog = new Dialog<>();
                    consoleDialog.setTitle("Select Console Type");
                    consoleDialog.setHeaderText("Please select the console type(s):");

                    //initializing checkboxes
                    CheckBox xboxCheckBox = new CheckBox("Xbox");
                    CheckBox ps5CheckBox = new CheckBox("PS5");

                    // Added check boxes to the dialog
                    VBox checkBoxesBox = new VBox(10, xboxCheckBox, ps5CheckBox);
                    consoleDialog.getDialogPane().setContent(checkBoxesBox);
                    consoleDialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

                    // show dialogue and let user select one of the following
                    Optional<ButtonType> consoleResult = consoleDialog.showAndWait();

                    if (consoleResult.isPresent() && consoleResult.get() == ButtonType.OK) {
                        if (xboxCheckBox.isSelected()) {
                            //here we used a different helper function because the platformtype is actually an int
                            filterAndDisplayResultsPlatformType(1);
                        }
                        if (ps5CheckBox.isSelected()) {
                            //here we used a different helper function because the platformtype is actually an int
                            filterAndDisplayResultsPlatformType(2);
                        }
                        if (ps5CheckBox.isSelected() && xboxCheckBox.isSelected()) {
                            //here we used a different helper function because the platformtype is actually an int
                            filterAndDisplayResultsPlatformTypeBoth(1,2);
                        }
                    }
                }
            }
        } catch (Exception e) {
            outputLabel.setTextFill(Color.RED);
            outputLabel.setText("An error occurred while filtering by platform.");
        }
    }

    private void filterAndDisplayResultsPlatformTypeBoth(int xbox, int ps5) {
        boolean isGameFound = false;
        StringBuilder sb = new StringBuilder();
        sb.append(GAME_HEADER).append("\n").append(GAME_SEP).append("\n");

        for (GameAndPlayer gameAndPlayer : data.getGameAndPlayerList()) {
            if (gameAndPlayer.getGame().getGamePlatformType() == xbox || gameAndPlayer.getGame().getGamePlatformType() == ps5) {
                sb.append(String.format(GAME_NAME_FORMAT, gameAndPlayer.getGame().getGameName(), gameAndPlayer.getGame().getGamePlatform(), gameAndPlayer.getGame().getGamePlatformType(), gameAndPlayer.getGame().getGameVersion(), gameAndPlayer.getPlayer().getPlayerName(), gameAndPlayer.getPlayer().isPlayerRecord(), gameAndPlayer.getPlayer().getPlayerID(), gameAndPlayer.getPlayer().getPlayerRank())).append("\n");
                isGameFound = true;
            }
        }

        if (isGameFound) {
            displayRecords.setText(sb.toString());
        } else {
            outputLabel.setTextFill(Color.RED);
            outputLabel.setText("No game found with platform console. " );
        }
    }

    private void filterAndDisplayResultsPlatform(String platform) {
        boolean isGameFound = false;
        StringBuilder sb = new StringBuilder();
        sb.append(GAME_HEADER).append("\n").append(GAME_SEP).append("\n");

        for (GameAndPlayer gameAndPlayer : data.getGameAndPlayerList()) {
            if (gameAndPlayer.getGame().getGamePlatform().equalsIgnoreCase(platform)) {
                sb.append(String.format(GAME_NAME_FORMAT, gameAndPlayer.getGame().getGameName(), gameAndPlayer.getGame().getGamePlatform(), gameAndPlayer.getGame().getGamePlatformType(), gameAndPlayer.getGame().getGameVersion(), gameAndPlayer.getPlayer().getPlayerName(), gameAndPlayer.getPlayer().isPlayerRecord(), gameAndPlayer.getPlayer().getPlayerID(), gameAndPlayer.getPlayer().getPlayerRank())).append("\n");
                isGameFound = true;
            }
        }

        if (isGameFound) {
            displayRecords.setText(sb.toString());
        } else {
            outputLabel.setTextFill(Color.RED);
            outputLabel.setText("No game found with platform " + platform);
        }
    }

    private void filterAndDisplayResultsPlatformType(int platformType) {
        boolean isGameFound = false;
        StringBuilder sb = new StringBuilder();
        sb.append(GAME_HEADER).append("\n").append(GAME_SEP).append("\n");

        for (GameAndPlayer gameAndPlayer : data.getGameAndPlayerList()) {
            if (gameAndPlayer.getGame().getGamePlatformType() == platformType) {
                sb.append(String.format(GAME_NAME_FORMAT, gameAndPlayer.getGame().getGameName(), gameAndPlayer.getGame().getGamePlatform(), gameAndPlayer.getGame().getGamePlatformType(), gameAndPlayer.getGame().getGameVersion(), gameAndPlayer.getPlayer().getPlayerName(), gameAndPlayer.getPlayer().isPlayerRecord(), gameAndPlayer.getPlayer().getPlayerID(), gameAndPlayer.getPlayer().getPlayerRank())).append("\n");
                isGameFound = true;
            }
        }

        if (isGameFound) {
            displayRecords.setText(sb.toString());
        } else {
            outputLabel.setTextFill(Color.RED);
            outputLabel.setText("No game found with platform type " + platformType);
        }
    }


    /**
        * is an action event for the filterPlayerIDButton
     * used to filter info by player ID
     * uses string builder to display the records
     * catches exceptions and displays error messages
     */
    @FXML
    void filterPlayerID(ActionEvent event) {
        try {
            //todo need its separate filter textbox in scenebuilder
            //todo optional make it so that it shows all ID when clicked(have a button beside that shows the ids when clicked)

            // Create a dialog for entering player ID
            TextInputDialog playerIDDialog = new TextInputDialog();
            playerIDDialog.setTitle("Filter by Player ID");
            playerIDDialog.setHeaderText("Enter the player ID to filter by:");
            Optional<String> playerIDResult = playerIDDialog.showAndWait();
            if (!playerIDResult.isPresent()) {
                return;
            }
            String playerID = playerIDResult.get();

            // Check if the input is a 5-digit number
            if (playerID.length() != 5 || !playerID.matches("[0-9]+")) {
                // If not, print an error message
                outputLabel.setTextFill(Color.RED);
                outputLabel.setText("That is not a number or the number is not 5 digits. Please enter a 5 digit number.");
                return;
            }
            // Use flag to check if player is found
            boolean isPlayerFound = false;
            // Loop through to see if any id matches
            for (GameAndPlayer gameAndPlayer : data.getGameAndPlayerList()) {
                // If id is found, print the details
                if (gameAndPlayer.getPlayer().getPlayerID().equals(playerID)) {
                    // Print the details attached to the playerid with header and seperator
                    StringBuilder sb = new StringBuilder();
                    sb.append(GAME_HEADER);
                    sb.append("\n");
                    sb.append(GAME_SEP);
                    sb.append("\n");
                    sb.append(String.format(GAME_NAME_FORMAT, gameAndPlayer.getGame().getGameName(), gameAndPlayer.getGame().getGamePlatform(), gameAndPlayer.getGame().getGamePlatformType(), gameAndPlayer.getGame().getGameVersion(), gameAndPlayer.getPlayer().getPlayerName(), gameAndPlayer.getPlayer().isPlayerRecord(), gameAndPlayer.getPlayer().getPlayerID(), gameAndPlayer.getPlayer().getPlayerRank()));
                    sb.append("\n");
                    displayRecords.setText(sb.toString());
                    isPlayerFound = true;
                    break;
                }
            }

            // If no player is found, print a message
            if (!isPlayerFound) {
                outputLabel.setText("No player found with ID " + playerID);
            }
            // Catch exceptions and display error message
        } catch (Exception e) {
            outputLabel.setText("An error occurred while filtering by Player ID.");
        }
    }





        /**
         * for printing both game and player data
         * checks for exceptions and displays error messages
         */
        @FXML
        void gameAndPlayer(ActionEvent event) {
            // Try to view the records
            try {
                viewRecords();
                // If successful, print a success message
                outputLabel.setTextFill(Color.GREEN);
                outputLabel.setText("Successfully loaded game and player data.");
                // Catch exceptions and display error message
            } catch (Exception e) {
                outputLabel.setTextFill(Color.RED);
                outputLabel.setText("Failed to load game and player data. Error: " + e.getMessage());
            }
        }
    ///Helper methods: VIEW RECORDS
    private void viewRecords() {
            // Get the list of game and player records from the Data class
        ArrayList<GameAndPlayer> gameAndPlayerList = data.getGameAndPlayerList();
        // Sort the list of game records in alphabetical order
        gameAndPlayerList.sort(new GameAndPlayerComparator());
        viewRecords(gameAndPlayerList);
    }
    ///Helper methods: VIEW RECORDS
    private void viewRecords(ArrayList<GameAndPlayer> gameAndPlayerList) {
        // Initialize a StringBuilder
        StringBuilder sb = new StringBuilder();
        // Print the header for the game records
        sb.append(GAME_HEADER);
        sb.append("\n");
        // Print a separator line
        sb.append(GAME_SEP);
        sb.append("\n");
        // Loop through each game record in the list of game records
        for (GameAndPlayer a : data.getGameAndPlayerList()) {
            // Print a new line for each game record
            sb.append("\n");
            // Print the details of the game record, including game name, platform, platform type, version, player name, player record, player ID, and player rank
            sb.append(String.format(GAME_NAME_FORMAT, a.getGame().getGameName(), a.getGame().getGamePlatform(), a.getGame().getGamePlatformType(), a.getGame().getGameVersion(), a.getPlayer().getPlayerName(), a.getPlayer().isPlayerRecord(), a.getPlayer().getPlayerID(), a.getPlayer().getPlayerRank()));
        }
        displayRecords.setText(sb.toString());
    }





    /**
     * for printing only game data
     * checks for exceptions and displays error messages
     */
    @FXML
        void gameOnly(ActionEvent event) {
            try {
                // Try to view the games
                viewGames();
                // If successful, print a success message
                outputLabel.setTextFill(Color.GREEN);
                outputLabel.setText("Successfully loaded game data.");
                // Catch exceptions and display error message
            } catch (Exception e) {
                outputLabel.setTextFill(Color.RED);
                outputLabel.setText("Failed to load game data. Error: " + e.getMessage());
            }
        }

    //Helper methods: VIEW GAME ONLY
    private void viewGames() {
        // Get the list of game records from the Data class
        ArrayList<Game> gameOnlyList = data.getGameOnlyList();
        // Sort the list of game records in alphabetical order
        gameOnlyList.sort(new GameComparator());
        viewGames(gameOnlyList);
    }
    ///Helper methods: VIEW GAME ONLY
    private void viewGames(ArrayList<Game> gameOnlyList) {
        StringBuilder sb = new StringBuilder();
        // Print the header for the games
        sb.append(GAME_ONLY_HEADER);
        sb.append("\n");
        // Print a separator line
        sb.append(GAME_ONLY_SEP);
        sb.append("\n");
        // Loop through each game in the list of games
        for (Game game : data.getGameOnlyList()) {
            // Print the details of the game in a new line
            // The details include game name, platform, platform type, and version
            sb.append(String.format(GAME_ONLY_NAME_FORMAT + "%n", game.getGameName(), game.getGamePlatform(),

                    game.getGamePlatformType(), game.getGameVersion()));
        }
        displayRecords.setText(sb.toString());
    }





    /**
     * for printing only player data
     * checks for exceptions and displays error messages
     */
    @FXML
    void playerOnly(ActionEvent event) {
        try {
            // Try to view the players
            viewPlayers();
            outputLabel.setTextFill(Color.GREEN);
            outputLabel.setText("Successfully loaded player data.");
        } catch (Exception e) {
            // Catch exceptions and display error message
            outputLabel.setTextFill(Color.RED);
            outputLabel.setText("Failed to load player data. Error: " + e.getMessage());
        }
    }
    ///Helper methods: VIEW PLAYER ONLY
    private void viewPlayers() {
        // Get the list of player records from the Data class
        ArrayList<Player> playerOnlyList = data.getPlayerOnlyList();
        // Sort the list of player records in alphabetical order
        playerOnlyList.sort(new PlayerComparator());
        viewPlayers(playerOnlyList);
    }
    ///Helper methods: VIEW PLAYER ONLY
    private void viewPlayers(ArrayList<Player> playerOnlyList) {
        StringBuilder sb = new StringBuilder();
        // Print the header for the players
        sb.append(PLAYER_ONLY_HEADER);
        sb.append("\n");
        // Print a separator line
        sb.append(PLAYER_ONLY_SEP);
        sb.append("\n");
        // Loop through each player in the list of players
        for (Player player : playerOnlyList) {
            // Print the details of the player in a new line
            // The details include player name, record, ID, and rank
            sb.append(String.format(PLAYER_ONLY_NAME_FORMAT + "%n", player.getPlayerName(), player.isPlayerRecord(), player.getPlayerID(), player.getPlayerRank()));
        }
        displayRecords.setText(sb.toString());
    }


    /**
     * loads a file
     * displays records after loaded
     */

    @FXML
    void load(ActionEvent event) {
        // Create a file chooser
        loadFile = null;
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Load a File");
        fileChooser.setInitialDirectory(new File("."));
        fileChooser.setInitialFileName("data.csv");
        File file = fileChooser.showOpenDialog(new Stage());

        // Check if a file was selected
        if (file != null) {
            load(file);
            loadFile = file;
            viewRecords();
        }
    }

    ///Helper method: LOAD
    private void load(File file) {
        outputLabel.setTextFill(Color.BLACK);
        outputLabel.setText("");
        // Load the file using the FileLoader class
        Data loadedData = FileLoader.load(file);
        // If the loaded data is null, print an error message
        if (loadedData == null) {
            outputLabel.setTextFill(Color.RED);
            outputLabel.setText("Failed to load data from file: " + file.getName());
            // If the loaded data is not null, set the data and print a success message
        } else {
            this.data = loadedData;
            outputLabel.setTextFill(Color.GREEN);
            outputLabel.setText("Data loaded successfully: " + file.getName());
            viewRecords();
        }
    }



    /**
     * for removing player info
     * gets player name and player ID using dialog boxes
     * creates a confirmation dialog
     * if mathces are found, deletes the player info
     * checks for exceptions and displays error messages
     */

        @FXML
        void removePlayerInfo(ActionEvent event) {
            //create a dialog for player name
            TextInputDialog nameDialog = new TextInputDialog();
            //set the title and Header of the dialog
            nameDialog.setTitle("Remove Player");
            nameDialog.setHeaderText("Enter the player name you want to remove:");
            //show the dialog and wait for the user's response
            Optional<String> nameResult = nameDialog.showAndWait();
            //if the user did not enter anything, return
            if (!nameResult.isPresent()) {
                return;
            }
            //  get the player name
            String name = nameResult.get();

            // Create a dialog for player ID
            TextInputDialog idDialog = new TextInputDialog();
            // Set the title and header of the dialog
            idDialog.setTitle("Remove Player");
            idDialog.setHeaderText("Enter the player ID associated with player " + name + ":");
            // Show the dialog and wait for the user's response
            Optional<String> idResult = idDialog.showAndWait();
            // If the user did not enter anything, return
            if (!idResult.isPresent()) {
                return;
            }
            // Get the player ID
            String ID = idResult.get();

            // Create a confirmation dialog
            Alert confirmDialog = new Alert(Alert.AlertType.CONFIRMATION);
            // Set the title, header text, and content text of the dialog
            confirmDialog.setTitle("Confirmation Dialog");
            confirmDialog.setHeaderText("Clear All Data");
            confirmDialog.setContentText("Would you like to clear all data associated with " + name + ", player ID: " + ID + " ?");
            // Show the dialog and wait for the user's response
            Optional<ButtonType> confirmResult = confirmDialog.showAndWait();

            // If the user confirmed
            if (confirmResult.isPresent() && confirmResult.get() == ButtonType.OK) {
                // Accessing data.deleteSpecificPlayer function
                boolean isDeleted = data.deleteSpecificPlayer(name, ID);
                // If the player is deleted successfully print a success message
                if (isDeleted) {
                    outputLabel.setTextFill(Color.GREEN);
                    outputLabel.setText("Player information has been deleted");
                } else {
                    // If the player is not deleted print an error message
                    outputLabel.setTextFill(Color.RED);
                    outputLabel.setText("The player ID and player name you mentioned does not exist in the record.");
                }
            } else {
                // If not confirmed a message will be printed
                outputLabel.setTextFill(Color.RED);
                outputLabel.setText("Data was not cleared. Returning back to main menu.");
            }
        }


    /**
     * saves the data to a file
     */

    //todo:needs to be saved in the same format its read from
    @FXML
    void save(ActionEvent event) {
        File saveFile = loadFile;

        if(saveFile == null){
            saveAs(event);
            return;
        }
        //print a success message if the data is saved successfully
        if(FileSaver.save(saveFile, this.data)){
            outputLabel.setTextFill(Color.GREEN);
            outputLabel.setText("Data saved successfully to file: " + saveFile.getName());
            //print an error message if the data is not saved
        }else {
            outputLabel.setTextFill(Color.RED);
            outputLabel.setText("Failed to save data to file: " + saveFile.getName());
        }

    }

    /**
     * saves the data to a file
     */
    @FXML
    void saveAs(ActionEvent event){
        // Create a file chooser
        FileChooser fileChooser = new FileChooser();
        // Set the title of the file chooser
        fileChooser.setTitle("Save As");
        File initialDir = new File(".");
        if (!initialDir.exists() || !initialDir.isDirectory()) {
            initialDir = new File(System.getProperty("user.home"));
        }
        fileChooser.setInitialDirectory(initialDir);
        fileChooser.setInitialFileName("data.csv");
        File file = null;
        try {
            file = fileChooser.showSaveDialog(new Stage());
            //if the file is null, print an error message
        } catch (Exception e) {
            outputLabel.setTextFill(Color.RED);
            outputLabel.setText("Failed to open file chooser due to invalid folder. Please try again.");
        }
        //if the file is null, print an error message
        if(file == null){
            outputLabel.setTextFill(Color.RED);
            outputLabel.setText("No file selected.");
            return;
        }
        //print a success message if the data is saved successfully
        if(FileSaver.save(file,this.data)){
            loadFile = file;
            outputLabel.setTextFill(Color.GREEN);
            outputLabel.setText("Data saved successfully to file: " + file.getName());
            //print an error message if the data is not saved
        }else {
            outputLabel.setTextFill(Color.RED);
            outputLabel.setText("Failed to save data to file: " + file.getName());
        }
    }



    /**
     * search for player info
     * gets player name and player ID using dialog boxes
     * creates a confirmation dialog
     * if matches are found, displays the player info
     * checks for exceptions and displays error messages
     */
    @FXML
    void searchPlayerInfo(ActionEvent event) {
            try {
                // Create a dialog for player name
                TextInputDialog playerNameDialog = new TextInputDialog();
                // Set the title and header of the dialog
                playerNameDialog.setTitle("Search for Player");
                playerNameDialog.setHeaderText("Enter the player name you want to search:");
                // Show the dialog and wait for the user's response
                Optional<String> playerNameResult = playerNameDialog.showAndWait();
                if (!playerNameResult.isPresent()) {
                    return;
                }
                // Get the player name
                String playerName = playerNameResult.get();
                // Create a dialog for player ID
                TextInputDialog playerIDDialog = new TextInputDialog();
                // Set the title and header of the dialog
                playerIDDialog.setTitle("Search for Player");
                playerIDDialog.setHeaderText("Enter the player ID associated with player " + playerName + ":");
                // Show the dialog and wait for the user's response
                Optional<String> playerIDResult = playerIDDialog.showAndWait();
                // If the user did not enter anything, return
                if (!playerIDResult.isPresent()) {
                    return;
                }
                // Get the player ID
                String playerID = playerIDResult.get();

                // Use flag to check if player is found
                boolean isPlayerFound = false;

                //loop through to see if any player name matches
                for (GameAndPlayer gameAndPlayer : data.getGameAndPlayerList()) {
                    // if player name is found
                    if (gameAndPlayer.getPlayer().getPlayerName().equals(playerName) && gameAndPlayer.getPlayer().getPlayerID().equals(playerID)) {
                        //put the details of the player in a string builder
                        StringBuilder sb = new StringBuilder();
                        // Print the header and separator
                        sb.append(GAME_HEADER);
                        sb.append("\n");
                        sb.append(GAME_SEP);
                        sb.append("\n");
                        // Print the details attached to the player name
                        sb.append(String.format(GAME_NAME_FORMAT, gameAndPlayer.getGame().getGameName(), gameAndPlayer.getGame().getGamePlatform(), gameAndPlayer.getGame().getGamePlatformType(), gameAndPlayer.getGame().getGameVersion(), gameAndPlayer.getPlayer().getPlayerName(), gameAndPlayer.getPlayer().isPlayerRecord(), gameAndPlayer.getPlayer().getPlayerID(), gameAndPlayer.getPlayer().getPlayerRank()));
                        sb.append("\n");
                        displayRecords.setText(sb.toString());
                        isPlayerFound = true;
                        break;
                    }
                }

                // If no player is found, print a message
                if (!isPlayerFound) {
                    outputLabel.setText("No player found with name " + playerName);
                }
                // Catch exceptions and display error message
            } catch (Exception e) {
                outputLabel.setText("An error occurred while searching for Player Info.");
            }
    }




    @FXML
    void viewTopGames (ActionEvent event) {
        try {
            // Get the player counts for each game from the Data class
            HashMap<String, Integer> gamePlayerCounts = data.getGamesWithPlayerCounts();
            //convert the hashMap to an ArrayList
            ArrayList<String> games = new ArrayList<>(gamePlayerCounts.keySet());
            //using the GamePlayerCountComparator (custom comparator)
            Collections.sort(games, new GamePlayerCountComparator(gamePlayerCounts));

            // Initialize StringBuilder
            StringBuilder sb = new StringBuilder();
            // Loop through each game in the sorted list of games
            for (String gameName: games){
                sb.append(String.format("Game: %s , Players: %d%n", gameName, gamePlayerCounts.get(gameName)));
            }
            // set this to a label of choice, i put it as Player Label as a placeholder
            displayRecords.setText(sb.toString());
            outputLabel.setTextFill(Color.GREEN);
            outputLabel.setText("Successfully loaded top players for certain game data.");
        } catch (Exception e) {
            outputLabel.setTextFill(Color.RED);
            outputLabel.setText("Failed to load top players for certain game data. Error: " + e.getMessage());
        }
    }


    //todo: working just needs to implement changes where it has its own textbox/field in to enter data
    @FXML
    void topPlayersToACertainGame(ActionEvent event) {

        //creating a dialogue to get text input for the selection of the game
        TextInputDialog gameNameDialog = new TextInputDialog();
        gameNameDialog.setTitle("Filter by a Certain Game");
        gameNameDialog.setHeaderText("Please enter the name of the game:");
        //getting the game name
        Optional<String> gameNameEntry = gameNameDialog.showAndWait();

        //if game name is not left blank
        if (gameNameEntry.isPresent()) {


            String gameName = gameNameEntry.get();
            boolean validInput = false;
            //creating an array for top 5
            Player[] topPlayers = new Player[5];

            // enhanced for loop to loop through the arraylist
            for (GameAndPlayer record : data.getGameAndPlayerList()) {
                //if name matches
                if (record.getGame().getGameName().equals(gameName)) {

                    //switching the boolean counter
                    validInput = true;

                    //using a nested loop to filter the top players
                    for (int i = 0; i < topPlayers.length; i++) {

                        if (topPlayers[i] == null || record.getPlayer().getPlayerRank() < topPlayers[i].getPlayerRank()) {
                            for (int j = topPlayers.length - 1; j > i; j--) {
                                topPlayers[j] = topPlayers[j - 1];
                            }
                            topPlayers[i] = record.getPlayer();
                            break;
                        }
                    }
                }
            }

            // using a string builder and a loop to print the top 5 players for that game
            if (validInput) {
                StringBuilder output = new StringBuilder("Top five players of " + gameName + ":\n");
                for (int i = 0; i < topPlayers.length && topPlayers[i] != null; i++) {
                    output.append("#").append(i + 1).append(": ").append(topPlayers[i].getPlayerName()).append(" | rank in game: ").append(topPlayers[i].getPlayerRank()).append("\n");
                }
                //print record
                displayRecords.setText(output.toString());

                //success message
                outputLabel.setTextFill(Color.GREEN);
                outputLabel.setText(gameNameEntry + " Rankings. ");
            } else {
                //if empty field or not a valid game print error message
                outputLabel.setTextFill(Color.RED);
                outputLabel.setText("Invalid game. Please enter a valid game.");
            }
        }

    }



    @FXML
    void updatePlayerRecord() {
        // Create a dialog for player ID
        TextInputDialog playerIDDialog = new TextInputDialog();
        //set the title and header of the dialog
        playerIDDialog.setTitle("Update Player Information");
        playerIDDialog.setHeaderText("Enter the player ID for which you would like to update information:");
        //show the dialog and wait for the user's response
        Optional<String> playerIDResult = playerIDDialog.showAndWait();
        if (!playerIDResult.isPresent()) {
            return;
        }
        //get the player ID
        String playerID = playerIDResult.get();

        // Initialize the variable to hold the player to update as null initially
        Player playerToUpdate;

        // Attempt to find the first GameAndPlayer object that matches the player ID
        Optional<GameAndPlayer> matchingGameAndPlayer = data.getGameAndPlayerList().stream()
                .filter(gameAndPlayer -> gameAndPlayer.getPlayer().getPlayerID().equals(playerID))
                .findFirst();

        // Check if a matching GameAndPlayer object was found
        if (matchingGameAndPlayer.isPresent()) {
            // If found, extract the Player object from the GameAndPlayer object
            playerToUpdate = matchingGameAndPlayer.get().getPlayer();
        } else {
            playerToUpdate = null;
            // If no matching GameAndPlayer object was found, playerToUpdate remains null
        }

        if (playerToUpdate == null) {
            outputLabel.setTextFill(Color.RED);
            outputLabel.setText("No player found with ID " + playerID);
            return;
        }

        // Create the custom dialog for updating player info
        Dialog<Void> dialog = new Dialog<>();
        dialog.setTitle("Update Player Information");
        // Set the header text
        dialog.setHeaderText("Update details for Player ID: " + playerID);

        // Set the button types
        ButtonType applyButtonType = new ButtonType("Apply Changes", ButtonType.OK.getButtonData());
        // Add the button types to the dialogPane
        dialog.getDialogPane().getButtonTypes().addAll(applyButtonType, ButtonType.CANCEL);
        GridPane grid = new GridPane();
        //set the horizontal and vertical gap
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));

        // Create the player name, id, rank, and record labels and fields
        TextField playerNameTextField = new TextField(playerToUpdate.getPlayerName());
        playerNameTextField.setPromptText("New Player Name");
        TextField playerIDTextField = new TextField(playerToUpdate.getPlayerID());
        playerIDTextField.setPromptText("New Player ID");
        TextField playerRankTextField = new TextField(String.valueOf(playerToUpdate.getPlayerRank()));
        playerRankTextField.setPromptText("New Player Rank");

        // Create the radio buttons for record and add them to a toggle group
        ToggleGroup recordToggleGroup = new ToggleGroup();
        //yes and no radio buttons
        RadioButton recordYes = new RadioButton("Yes");
        recordYes.setToggleGroup(recordToggleGroup);
        RadioButton recordNo = new RadioButton("No");
        recordNo.setToggleGroup(recordToggleGroup);
        // Assume the player does not hold a record by default
        recordNo.setSelected(true);

        // Add the labels and fields to the grid and set their positions
        //player name
        grid.add(new Label("Player Name:"), 0, 0);
        grid.add(playerNameTextField, 1, 0);
        //player id
        grid.add(new Label("Player ID:"), 0, 1);
        grid.add(playerIDTextField, 1, 1);
        //player rank
        grid.add(new Label("Player Rank:"), 0, 2);
        grid.add(playerRankTextField, 1, 2);
        //player record
        grid.add(new Label("Holds Record:"), 0, 3);
        grid.add(recordYes, 1, 3);
        grid.add(recordNo, 2, 3);

        dialog.getDialogPane().setContent(grid);

        // Set action on Apply button
        dialog.setResultConverter(dialogButton -> {
            // If the Apply button is clicked
            if (dialogButton == applyButtonType) {
                String newName = playerNameTextField.getText().trim();
                // If the new name is not empty, update the player name
                if (!newName.isEmpty()) {
                    playerToUpdate.setPlayerName(newName);
                }
                // Get the new ID
                String newID = playerIDTextField.getText().trim();
                // If the new ID is not empty, update the player ID
                if (!newID.isEmpty()) {
                    playerToUpdate.setPlayerID(newID);
                }
                // Get the new rank
                String newRank = playerRankTextField.getText().trim();
                // If the new rank is not empty, update the player rank
                if (!newRank.isEmpty()) {
                    try {
                        // Check if rank already exists
                        int rank = Integer.parseInt(newRank);
                        playerToUpdate.setPlayerRank(rank);
                        // If the rank is already taken, throw an exception
                    } catch (NumberFormatException e) {
                        // Display the error message in the output label and return to the menu
                        outputLabel.setTextFill(Color.RED);
                        outputLabel.setText("Invalid rank format.");
                        return null;
                    }
                }
                // Get the new record
                boolean newRecord = recordYes.isSelected();
                // Update the player record
                playerToUpdate.setPlayerRecord(newRecord);
                // Print a success message
                outputLabel.setTextFill(Color.GREEN);
                outputLabel.setText("Player record updated successfully.");
            }
            return null;
        });
        // Show the dialog and wait for the user's response
        dialog.showAndWait();
    }
    }

        /*
        //have a sperate textfield for playerID

        TextInputDialog playerIDDialog = new TextInputDialog();
        playerIDDialog.setTitle("Update Player Information");
        playerIDDialog.setHeaderText("Enter the player ID for which you would like to update information on:");
        Optional<String> playerIDResult = playerIDDialog.showAndWait();
        if (!playerIDResult.isPresent()) {
            return;
        }
        String playerID = playerIDResult.get();

        //stores the player to update
        Player playerToUpdate = null;
        for (GameAndPlayer gameAndPlayer : data.getGameAndPlayerList()) {
            if (gameAndPlayer.getPlayer().getPlayerID().equals(playerID)) {
                playerToUpdate = gameAndPlayer.getPlayer();
                break;
            }
        }

        if (playerToUpdate == null) {
            outputLabel.setText("No player found with ID " + playerID);
            return;
        }
        //possibly change this to a popup that displays three button options

        // Create the custom dialog.
        Dialog<Player> dialog = new Dialog<>();
        dialog.setTitle("Player Information");
        dialog.setHeaderText("Enter player details:");

        // Set the button types.
        ButtonType applyButtonType = new ButtonType("Apply Changes", ButtonType.OK.getButtonData());
        dialog.getDialogPane().getButtonTypes().addAll(applyButtonType, ButtonType.CANCEL);

        // Create the player name, id, and rank labels and fields.
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));

        TextField playerNameTextField = new TextField();
        playerNameTextField.setPromptText("Player Name");
        TextField playerIDTextField = new TextField();
        playerIDTextField.setPromptText("Player ID");
        TextField playerRankTextField = new TextField();
        playerRankTextField.setPromptText("Player Rank");

        grid.add(new Label("Player Name:"), 0, 0);
        grid.add(playerNameTextField, 1, 0);
        grid.add(new Label("Player ID:"), 0, 1);
        grid.add(playerIDTextField, 1, 1);
        grid.add(new Label("Player Rank:"), 0, 2);
        grid.add(playerRankTextField, 1, 2);

        dialog.getDialogPane().setContent(grid);

        // Request focus on the player name field by default.
        dialog.getDialogPane().setOnZoom(event -> playerNameTextField.requestFocus());

        String newName = playerNameTextField.getText();
        playerToUpdate.setPlayerName(newName);

//        boolean newRecord = newRecordRadioButton.isSelected();
//        playerToUpdate.setPlayerRecord(newRecord);

        String newID = playerIDTextField.getText();
        playerToUpdate.setPlayerID(newID);

        String newRank = playerRankTextField.getText();


        try {
            // Check if rank already exists
            for (GameAndPlayer gameAndPlayer : data.getGameAndPlayerList()) {
                if (gameAndPlayer.getPlayer().getPlayerRank() == newRank) {
                    throw new IllegalArgumentException("Rank already exists.");
                }
            }

            playerToUpdate.setPlayerRank(newRank);
        } catch (IllegalArgumentException e) {
            // Display the error message in the output label and return to the menu
            outputLabel.setText(e.getMessage());
            return;
        }
        outputLabel.setText("Player record updated successfully.");



        }

         */



