package ca.ucalgary.hata.cpsc233w24demo3; /**
 * Demo 2 of the E-SPORTS TRACKER
 * Tutorial 14(All three of us)
 * John Vu 30204314
 * Hamza Ata 30227411
 * Martin Van 10130563
 * 03/20/2024
 *
 */
import ca.ucalgary.hata.cpsc233w24demo3.objects.Game;
import ca.ucalgary.hata.cpsc233w24demo3.objects.GameAndPlayer;
import ca.ucalgary.hata.cpsc233w24demo3.comparators.GamePlayerCountComparator;
import ca.ucalgary.hata.cpsc233w24demo3.objects.Player;
import ca.ucalgary.hata.cpsc233w24demo3.util.FileLoader;
import ca.ucalgary.hata.cpsc233w24demo3.util.FileSaver;

import java.io.File;
import java.util.*;

public class Menu {
    private static Data data = new Data();
    private static final Scanner scanner = new Scanner(System.in);
    private static final ArrayList<String> listOfOptions = new ArrayList<>();
    static {
        listOfOptions.add("Exit."); //0
        listOfOptions.add("Enter a new game and player record in the tracker"); //1
        listOfOptions.add("Print all the records"); //2
        listOfOptions.add("Print all the games");//3
        listOfOptions.add("Print all the players");//4
        listOfOptions.add("Print all the top games");//5
        listOfOptions.add("Print all the top players to a certain game");//6
        listOfOptions.add("Search information on specific player");//7
        listOfOptions.add("Remove specific player information");//8
        listOfOptions.add("Filter using game version");//9
        listOfOptions.add("Filter using Platform");//10
        listOfOptions.add("Filter using player ID");//11
        listOfOptions.add("Update player record");//12
        listOfOptions.add("Load.");//13
        listOfOptions.add("Save");//14
        listOfOptions.add("Clear all data");//15

    }
    private static String optMessage = """
            E-SPORTS TRACKER: Store games, players and their records for video games
            \tFollowing are the menu Options
            """;
    static {
        StringBuilder sb = new StringBuilder();
        sb.append(optMessage);
        for (int i = 0; i < listOfOptions.size(); i++)
        {
            sb.append(String.format("\t%d. %s\n", i, listOfOptions.get(i)));
        }
        optMessage = sb.toString();
    }

    /**
     * This method is used to display the menu options and get the user's choice.
     * It uses a loop to display the menu options and get the user's choice.
     * if the user enters 0, the loop breaks and the program ends.
     * if any of the numbers on the list it redirects to the method that corresponds to the number.
     * if the user enters a number that is not on the list, it prints a message saying the option is not recognized.
     * if the user enters nothing it will continue to the next menu and print a message saying invalid input.
     *
     */
    public static void menuLoop(File file) {
        //initialized variables
        if(file != null){
            menuLoad(file);
        }
        String choice;
        int option;
        //loop to display the menu options and get the user's choice
        while (true){
            System.out.println(optMessage);
            choice = scanner.nextLine();

            //if the user enters a nothing or a non-integer, it will print a message saying invalid input and reprint the menu
            try {
                option = Integer.parseInt(choice);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }
            //if the user enters 0, the loop breaks and the program ends displaying a message saying thanks for using the program
            if(option == 0) {
                break;
            }
            //if the user enters a number that is out of range of the list, it will print a message saying the option is not recognized
            if(option > 0 && option < listOfOptions.size()){
                System.out.printf("Selected option %d. %s%n", option, listOfOptions.get(option));
                System.out.println("Press Enter key to continue");
                scanner.nextLine();
            }
            switch (option){
                case 1 -> menuEnterNewRecord();
                case 2 -> menuPrintAllRecord();
                case 3 -> menuPrintAllGames();
                case 4 -> menuPrintAllPlayers();
                case 5 -> menuPrintTheTopGames();
                case 6 -> menuPrintTopPlayersToACertainGame();
                case 7 -> menuSearchPlayerInfo();
                case 8 -> menuRemovePlayer();
                case 9 -> menuFilterGameVersion();
                case 10 -> menuFilterUsingPlatform();
                case 11 -> menuFilterUsingPlayerID();
                case 12 -> menuUpdatePlayerRecord();
                case 13 -> menuLoad();
                case 14 -> menuSave();
                case 15 -> clearAllData();
                default -> System.out.printf("Option %d not recognized! %n", option);
            }
            System.out.println("Press Enter key to see menu again.");
            scanner.nextLine();
        }
        System.out.printf("Thanks for using this program.%nBye!%n");
    }



    //Formating variables set as static FINAL GAME_NAME_FORMAT is used for spacing (used in gameplayer list)
    private static final String GAME_NAME_FORMAT = "%-15s\t%-15s\t%-15s\t%-15s\t%-15s\t%-15s\t%-15s\t%-15s";
    //Game Header uses GAME_NAME_FORMAT to do indentation for the Headings (used in gameplayer list)
    private static final String GAME_HEADER = String.format(GAME_NAME_FORMAT, "Game Name", "Platform", "Platform type", "Version", "Player Name", "Player Record", "Player ID", "Player Rank");
    //used in gameOnlyList
    private static final String GAME_ONLY_NAME_FORMAT = "%-15s\t%-15s\t%-15s\t%-15s";
    //used in gameOnlyList
    private static final String GAME_ONLY_HEADER = String.format(GAME_ONLY_NAME_FORMAT, "Game Name", "Platform", "Platform type", "Version");
    //used in playerOnly list
    private static final String PLAYER_ONLY_NAME_FORMAT = "%-15s\t%-15s\t%-15s\t%-15s";
    //used in playerOnly list
    private static final String PLAYER_ONLY_HEADER = String.format(PLAYER_ONLY_NAME_FORMAT, "Player Name", "Player Record", "Player ID", "Player Rank");

    // creates a "---------------" based on the length of the headings of the header used in gameplayerlist
    private static String GAME_SEP = "";
    static
    {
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


    /**
     * This method is used to get the name of the game from the user.
     * repeats until a non-empty name is entered.
     * The entered name is then returned.
     *
     * @return The name of the game entered by the user.
     */
    private static String getGameName() {
        String gameName;
        do {
            // Ask the user to enter the game name
            System.out.println("Enter a new game name:");
            //get user input and convert it to uppercase
            gameName = scanner.nextLine().trim().toUpperCase();
            // Repeat the process until the user enters a non-empty name
        } while (gameName.isEmpty());
        // Return the entered name
        return gameName;
    }


    /**
     * This method is used to get the platform of the game from the user.
     * ask the user to select a platform (1 for PC, 2 for console) and repeats until a valid selection is made.
     * The selected platform is then returned.
     *
     * @return The platform of the game selected by the user. Returns "PC" if the user selects 1, "Console" if the user selects 2, and "Invalid selection" otherwise.
     */
    private static String getGamePlatform() {
        int gamePlatform = 0;
        while(gamePlatform != 1 && gamePlatform != 2){
            // Ask the user to select the platform
            System.out.println("Press 1 for PC and 2 for console");
            // store the user's selection
            gamePlatform = scanner.nextInt();
        }
        // if the user selects 1, return "PC", if the user selects 2, return "Console", otherwise return "Invalid selection"
        if (gamePlatform == 1) {
            return "PC";
        } else if (gamePlatform == 2) {
            return "Console";
        }
        return "Invalid selection";
    }



    /**
     * This method is used to get the platform type of the game from the user.
     * asks the user to select a platform type (1 for Xbox, 2 for PS5, 0 for PC) and repeats until a valid selection is made.
     * The selected platform type is then returned.
     *
     * @return The platform type of the game selected by the user. Returns 1 if the user selects Xbox, 2 if the user selects PS5, and 0 if the user selects PC.
     */
    private static int getGamePlatformType() {
        int gamePlatformType = -1;
        // Repeat the process until the user enters a valid platform type
        while (gamePlatformType != 1 && gamePlatformType != 2 && gamePlatformType != 0){
            // Ask the user to enter the platform type
            System.out.println("Please enter the platform type, for xbox press 1 and for PS5 press 2 \n " +
                    "(if you selected PC in the previous option select 0)");
            // Read the user's selection
            gamePlatformType = scanner.nextInt();
        }
        // Return the selected platform type
        return gamePlatformType;
    }

    /**
     * This method is used to get the version of the game from the user.
     * asks the user to enter the game version
     * repeats until a positive number is entered.
     * The entered version is then returned.
     *
     * @return The version of the game entered by the user.
     */
    private static double getGameVersion() {
        System.out.println("Please enter the game version:");
        String input;
        while (true) {
            input = scanner.nextLine();
            // Skip the rest of the loop if the input is empty or whitespace and prompt again
            if (input.trim().isEmpty()) {
                continue;
            }
            try {
                // Parse the input as a double
                double gameVersion = Double.parseDouble(input);

                // Check if the version is positive; if so, return it, otherwise prompt for a positive number
                if (gameVersion > 0.0) {
                    return gameVersion; // Return the valid version
                } else {
                    // Input is a number but not positive
                    System.out.println("Please enter a valid positive number.");
                }
            } catch (NumberFormatException e) {
                // Input is not a valid double, prompt user again
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    /**
     * This method is used to get the name of the player from the user.
     * gets the user to enter a player name
     * repeats until a non-empty name is entered.
     * The entered name is then returned.
     *
     * @return The name of the player entered by the user.
     */
    private static String getPlayerName() {
        String playerName;
        System.out.println("Enter a new player name:");
        do {
            // Read the input from the user and remove any leading or trailing spaces
            playerName = scanner.nextLine().trim();
            // Repeat the process until the user enters a non-empty name
        }while (playerName.isEmpty());
        // Return the entered name
        return playerName;
    }




    /**
     * This method is used to check if the player holds a record in the game.
     * asks the user to enter whether the player holds a record in the game (true or false).
     * The method reads the user's input and returns it as a boolean value.
     * If the input is not a boolean value, method will repeat until a boolean value is entered.
     *
     * @return playerRecord - a boolean value if the player holds a record in the game.
     */
    private static boolean getPlayerRecord() {
        boolean playerRecord;
        do{
            // Ask the user if the player holds a record in the game
            System.out.println("Please enter whether the player holds a record in this particular game (true or false)");
            // Read the user's input
            playerRecord = scanner.hasNextBoolean();
            scanner.nextLine();
            // Repeat the process until the user enters a valid boolean value
        }while(!playerRecord);
        // Return the entered value
        return playerRecord;
    }

    /**
     * This method is used to get the ID of the player.
     * It prompts the user to enter a 5 digit player ID and reads the user's input
     * repeats until the user enters a 5 digit ID.
     *
     * @return getplayerID - The ID of the player entered by the user.
     */
    private static String getPlayerID() {
        String getPlayerID = "";
        System.out.println("Please enter a 5 digit player ID");
        do{
            // Read the user's input
            getPlayerID = scanner.nextLine();
            // Repeat the process until the user enters a 5 digit ID
        }while(getPlayerID.length() != 5);
        // Return the entered ID
        return getPlayerID;
    }



    /**
     * This method is used to get the rank of the player.
     * asks the user to indicate the player's esports rank
     * The method repeats the process until the user enters a positive number.
     * The entered rank is then returned.
     *
     * @return selectRank - The rank of the player entered by the user.
     */
    private static int getPlayerRank() {
        int playerRank;
        System.out.println("Please indicate the player's game rank ");
        do {
            // Read the user's input
            playerRank = scanner.nextInt();
            // Repeat the process until the user enters a positive number
        }while (playerRank == 0 || playerRank < 0);
        // Return the entered rank
        return  playerRank;
    }



    /**
     * This method is used to enter a new game record.
     * Asks the user to enter information about a new game and player.
     * The method repeats the process until the game record is successfully stored.
     * The entered game and player details are then stored as a new game record.
     */
    private static void menuEnterNewRecord() {
        boolean doIT;
        int count  = 0;
        do {
            System.out.println("Enter information about a new game!");
            // Get the game details from the user
            String gameName = getGameName();
            String gamePlatform = getGamePlatform();
            int gamePlatformType = getGamePlatformType();
            double gameVersion = getGameVersion();
            // Get the player details from the user
            String playerName = getPlayerName();
            boolean playerRecord = getPlayerRecord();
            String playerID = getPlayerID();
            int playerRank = getPlayerRank();
            // Store the new game record
            doIT = data.StoreNewGame(gameName, gamePlatform,  gamePlatformType, gameVersion, playerName, playerRecord, playerID, playerRank);
            // Repeat the process until the game record is successfully stored
            if(doIT == true){
                System.out.println("Stored a new game");
            } else if (doIT ==false) {
                System.out.println("Could not add the game to the record due to duplication! ");
            }
            count++;
        }while(count == 0);

    }

//sdnuahsa
    /**
     * This method is used to print all the game and player records.
     * uses a loop to print the header for the game records
     * For each game record, it prints a new line and the details of the game record.
     * Prints game, platform, platform type, version, player name, player record, player ID, and player rank.
     */
    private static void menuPrintAllRecord() {
        // Print the header for the game records
        System.out.println(GAME_HEADER);
        // Print a separator line
        System.out.println(GAME_SEP);
        // Loop through each game record in the list of game records
        for(GameAndPlayer a : data.getGameAndPlayerList()){
            // Print a new line for each game record
            System.out.println();
            // Print the details of the game record, including game name, platform, platform type, version, player name, player record, player ID, and player rank
            System.out.printf(GAME_NAME_FORMAT,a.getGame().getGameName(), a.getGame().getGamePlatform(), a.getGame().getGamePlatformType(), a.getGame().getGameVersion(), a.getPlayer().getPlayerName(), a.getPlayer().isPlayerRecord(), a.getPlayer().getPlayerID(), a.getPlayer().getPlayerRank());
        }
    }


    /**
     * used to print all the games.
     * prints the header for the games and a separator line.
     * Prints game name, platform, platform type, and version.
     */
    private static void menuPrintAllGames() {
        // Print the header for the games
        System.out.println(GAME_ONLY_HEADER);
        // Print a separator line
        System.out.println(GAME_ONLY_SEP);
        // Loop through each game in the list of games
        for (Game game : data.getGameOnlyList()) {
            // Print the details of the game in a new line
            // The details include game name, platform, platform type, and version
            System.out.printf(GAME_ONLY_NAME_FORMAT + "%n", game.getGameName(), game.getGamePlatform(),
                    game.getGamePlatformType(), game.getGameVersion());
        }
    }

    /**
     * This method is used to print all the players.
     * prints the header for the players and a separator line.
     * For each player, it prints a new line and the details of the player.
     * Prints player name, player record, player ID, and player rank
     */
    private static void menuPrintAllPlayers() {
        // print the header for the players
        System.out.println(PLAYER_ONLY_HEADER);
        // print a separator line
        System.out.println(PLAYER_ONLY_SEP);
        // loop through all the players
        for (Player player : data.getPlayerOnlyList()) {
            // print the player details
            System.out.printf(PLAYER_ONLY_NAME_FORMAT + "%n", player.getPlayerName(), player.isPlayerRecord(), player.getPlayerID(), player.getPlayerRank());
        }
    }

    /**
     * This method is used to print the top games which are the games with the most players registered.
     * It first gets the player counts for each game from the Data class and stores them in a HashMap.
     * Then it converts the HashMap to a list.
     * It uses a nested for loop to sort the list by the player count in descending order.
     * it then loops through the sorted list and prints the game name and its player count in the format "Game: <game name>, Players: <player count>".
     */
    private static void menuPrintTheTopGames() {

//        // Get the player counts for each game from the Data class
//        HashMap<String, Integer> gamePlayerCounts = data.getGamesWithPlayerCounts();
//
//    // Convert the HashMap to a Arraylist
//        List<Map.Entry<String, Integer>> gameEntries = new ArrayList<>(gamePlayerCounts.entrySet());
//
//    // Use a nested for loop to sort the list by the player count
//        //check if i is less than the size of gameEntries-1
//        for (int i = 0; i < gameEntries.size() - 1; i++) {
//            // compares each game entry with the next one
//            for (int j = 0; j < gameEntries.size() - i - 1; j++) {
//                // If the first game has fewer players than the next game, swap their positions in the list
//                if (gameEntries.get(j).getValue() < gameEntries.get(j + 1).getValue()) {
//                    // Store the current game entry in a  aMap called currentGame
//                    Map.Entry<String, Integer> currentGame = gameEntries.get(j);
//                    //replace the current game with the next game in the list
//                    gameEntries.set(j, gameEntries.get(j + 1));
//                    //replace the next game with the original current game (that we saved in 'currentGame')
//                    gameEntries.set(j + 1, currentGame);
//                }
//            }
//        }
//
//// Loop through each entry in the sorted list
//        for (Map.Entry<String, Integer> gameEntry : gameEntries) {
//            // Print the game name and its player count in the format "Game: <game name>, Players: <player count>"
//            System.out.println("Game: " + gameEntry.getKey() + ", Players: " + gameEntry.getValue());
//        }

        // Get the player counts for each game from the Data class
        HashMap<String, Integer> gamePlayerCounts = data.getGamesWithPlayerCounts();
        //convert the hashMap to an ArrayList
        ArrayList<String> games = new ArrayList<>(gamePlayerCounts.keySet());
        //using the GamePlayerCountComparator (custom comparator)
        Collections.sort(games, new GamePlayerCountComparator(gamePlayerCounts));
        //printing the result
        for (String gameName: games){
            System.out.println("Game: " + gameName +  " , Players: " + gamePlayerCounts.get(gameName));
        }
    }





    /**
     * This method is used to print the top 5 players of a certain game.
     * prints avaible games for user to pick from
     * error checks if the input is not a valid game then throws an exception and prints a message.
     * once there is a valid input it loops through the game and player records.
     * if the game name matches the user's input, it loops through the topPlayers array.
     * add the player in ascending order to the topPlayers array.
     * prints the top 5 players of that game.
     */
    private static void menuPrintTopPlayersToACertainGame() {
        //use hashset to store the game names and so it won't print the same game multiple times
        HashSet<String>  gameNames = new HashSet<>();
        //get entries from the Data class
        for (Game game : data.getGameOnlyList()) {
            gameNames.add(game.getGameName());

        }
        //print the game names to pick from
        System.out.println("Available games:");
        for (String game : gameNames) {
            System.out.println(game);
        }
        //ask user to pick a game
        System.out.println("Please enter a game:");
        //create a string variable to store the user's input
        String gameName = "";

            //use flag to check if input is valid
        boolean validInput = false;

        // loop until the user enters a valid input
        while (!validInput) {
            gameName = scanner.nextLine();
            for (Game game : data.getGameOnlyList()) {
                if (game.getGameName().equals(gameName)) {
                    validInput = true;
                    break;
                }
            }
            //return error message if input is invalid
            if (!validInput) {
                System.out.println("Invalid game. Please enter a valid game.");
            }
        }

        //create an array of players to store the top 5 players
        Player[] topPlayers = new Player[5];

        //loop through the game and player records
        for (GameAndPlayer record : data.getGameAndPlayerList()) {
            //if the game name matches the user's input
            if (record.getGame().getGameName().equals(gameName)) {
                //then loop through the topPlayers array
                for (int i = 0; i < topPlayers.length; i++) {
                    //if the current player is null or the player's rank is less than the current player's rank
                    if (topPlayers[i] == null || record.getPlayer().getPlayerRank() < topPlayers[i].getPlayerRank()) {
                        //shift the players down in the array
                        for (int j = topPlayers.length - 1; j > i; j--) {
                            topPlayers[j] = topPlayers[j - 1];
                        }
                        //then add the current player to the array and break the loop
                        topPlayers[i] = record.getPlayer();
                        break;
                    }
                }
            }
        }

        //print the top 5 players of that game
        System.out.println("Top five players of " + gameName + ":");
        for (int i = 0; i < topPlayers.length && topPlayers[i] != null; i++) {
            System.out.println("#" + (i + 1) + ": " + topPlayers[i].getPlayerName());
        }
    }




    /**
     * This function allows you to search for a player and get their stats
     * */




    private static void menuSearchPlayerInfo() {
//
        //initializing a string for scanner
        String selectName;
        do {
            System.out.println("please enter the player name you want the stats of: ");
            selectName = scanner.nextLine();
        }while (selectName.length() == 0);
        //boolean for counter
        boolean nameFound = false;
        //looping through playerOnlyList
        for (GameAndPlayer a : data.getGameAndPlayerList())
        {
            //casting String type to a[data.INDEX_PLAYER_NAME]
            String playerName = (String) a.getPlayer().getPlayerName();
            //checking condition
            if (selectName.equals(playerName)) {
                nameFound = true;
                System.out.println();
                // Print the details of the game record, including game name, platform, platform type, version,
                // player name, player record, player ID, and player rank
                System.out.printf(GAME_NAME_FORMAT, a.getGame().getGameName(), a.getGame().getGamePlatform(),
                        a.getGame().getGamePlatformType(), a.getGame().getGameVersion(), a.getPlayer().getPlayerName(),
                        a.getPlayer().isPlayerRecord(), a.getPlayer().getPlayerID(), a.getPlayer().getPlayerRank());
                break;
            }
        }
        //if name not found
        if (nameFound == false){
            System.out.println("The following name does not exist");
        }


    }

    /** This function clears all data for all records*/
    private static void clearAllData() {
        String selection;
        //Keeps looping until user inputs 'Yes' or 'No'
        do {
            System.out.println("Would you like to clear all data? Yes/No ");
            selection = scanner.nextLine();

        }while (!selection.equals("Yes") && !selection.equals("No"));
        if (selection.equals("Yes"))
        {
            data.clearData(); //Goes to the clearData() in data.class which clears all data stored in ArrayLists/HM/HS
            System.out.println("Your data has now been cleared");
        } else {
            System.out.println("Data was not cleared now Returning back to main menu, please press enter");
            scanner.nextLine();
        }
    }

    /**
     * This method is used to remove a player from the data.
     * it initializes 3 string variables for the name, ID, and selection.
     * it uses a do-while loop to get the name of the player from the user.
     * uses another do-while loop to get the ID of the player from the user.
     * uses another do-while loop to get the user's confirmation to remove the player from the data.
     * if the user confirms, it calls the deleteSpecificPlayer method from the Data class to remove the player from the data.
     * if the user does not confirm, it prints a message saying the data was not cleared and returns to the main menu.
     */
    private static void menuRemovePlayer() {
        // Initializing 2 string variables
        String name;
        String selection;

        // Do-while loop for player name
        do {
            System.out.println("Please enter the player name you want to remove: ");
            name = scanner.nextLine();
        } while (name.length() == 0);

        String ID;
        // Do-while loop for player ID
        do {
            System.out.println("Please enter the player ID associated with player " + name + ":");
            ID = scanner.nextLine();
        } while (ID.length() != 5);

        // Do-while loop for confirmation
        do {
            System.out.println("Would you like to clear all data associated with " + name + ", player ID: " + ID + " (Yes/No)?");
            selection = scanner.nextLine();
        } while (!selection.equals("Yes") && !selection.equals("No"));

        // If confirmed
        if (selection.equals("Yes")) {
            // Accessing data.deleteSpecificPlayer function
            boolean isDeleted = data.deleteSpecificPlayer(name, ID);
            if (isDeleted) {
                System.out.println("Player information has been deleted.");
            } else {
                System.out.println("The player ID and player name you mentioned does not exist in the record.");
            }
            System.out.println("Please press enter to continue");
            scanner.nextLine();
        } else {
            // If not confirmed
            System.out.println("Data was not cleared. Returning back to main menu. Please press enter.");
            scanner.nextLine();
        }
    }


    /**
     * This method is filters details by a game version.
     * prints available game versions.
     * error checks if the input is not a valid number then throws an exception and prints a message.
     * once there is a valid input it loops to verify if the game version matches
     * if version is found it prints the details
     * if version is not found it prints an error message
     */
    private static void menuFilterGameVersion() {
        //print out available game versions
        System.out.println("Available game versions:");
        for (Double version : data.game_versionList_HM.keySet()) {
            System.out.println(version);
        }

        //ask user to pick
        System.out.println("Please enter the game version you want to filter by:");

        //initialize a double variable to store the user's input
        double version = 0.0;

        //use flag to check if input is valid
        boolean validInput = false;

        //loop until the user enters a valid input
        while (!validInput) {
            try {
                //get input
                version = scanner.nextDouble();
                scanner.nextLine();
                validInput = true;
                //catch if input is a non integer
            } catch (InputMismatchException e) {
                //print message if input is invalid
                System.out.println("Invalid input. Please enter a valid number.");
                scanner.nextLine(); // Consume the invalid input
            }
        }

        //use a flag to check if the game is found
        boolean isGameFound = false;

        //loop through game list
        for (Game game : data.getGameOnlyList()) {
            //if game is found, print the details
            if (game.getGameVersion() == version) {
                System.out.println(game.toString());
                isGameFound = true;
            }
        }

        //if no game is found, print a message
        if (!isGameFound) {
            System.out.println("No game found with version " + version);
        }
    }


    private static void menuFilterAGameUsingRank() {
        System.out.println("");

    }

    /**
     * This method is used to filter the game and player details by player ID.
     * it starts by printing the available player IDs.
     * then error checks:
     * if the input is not a valid 5-digit number or if the input is not an integer. it throws an exception and prints a message.
     * once valid id is put it loops to verify if the id matches
     * if id is found it prints the attatched details
     * if no id is found it prints the error message
     */
    private static void menuFilterUsingPlayerID() {
        //print out available player IDs
        System.out.println("Available player IDs:");
        for (String playerID : data.PlayerID_HS) {
            System.out.println(playerID);
        }

        //ask user to input player id
        System.out.println("Please enter a 5 digit player ID:");

        //create a string variable to store the user's input
        String playerID = "";

        //use flag to check valid inputs
        boolean validInput = false;

        //loop continues until the user enters a valid input
        while (!validInput) {
            try {
                playerID = scanner.nextLine();
                //if the input is not 5 digits throw an exception and print message
                if (playerID.length() != 5) {
                    throw new NumberFormatException();
                }
                validInput = true;
                //if input is non integer, throw exception and print message
            } catch (NumberFormatException e) {
                System.out.println("That is not a number or the number is not 5 digits. Please enter a 5 digit number.");
            }
        }

        //use flag to check if player is found
        boolean isPlayerFound = false;

        //loop through to see if any id matches
        for (GameAndPlayer gameAndPlayer : data.getGameAndPlayerList()) {
            //if id is found, print the details
            if (gameAndPlayer.getPlayer().getPlayerID().equals(playerID)) {
                //print the details attached to the playerid
                System.out.println(gameAndPlayer.toString());
                isPlayerFound = true;
            }
        }

        //uf no player found print error message
        if (!isPlayerFound) {
            System.out.println("No player found with ID " + playerID);
        }
    }

    /**
     * This method is used to filter the game and player details by platform.
     * it starts by asking the user to enter a platform.
     * it loops until a valid input is entered.
     * then it loops through the list to see if any platform matches.
     * if platform is found it prints the attatched details.
     * if no platform is found it prints the error message.
     */
    private static void menuFilterUsingPlatform() {

        // ask the user to enter a platform
        System.out.println("Please enter a platform (PC, PS5, Xbox):");

        // initialize a string variable to store the user's input
        String platform = "";

        // use a flag to check if the input is valid
        boolean validInput = false;

        // loop until a valid input is entered
        while (!validInput) {
            platform = scanner.nextLine();
            // check if the input is valid
            if (platform.equals("PC") || platform.equals("PS5") || platform.equals("Xbox")) {
                validInput = true;
            } else {
                // print a message if the input is invalid
                System.out.println("Invalid input. Please enter a valid platform (PC, PS5, Xbox).");
            }
        }

        // use flagging to check if game is found
        boolean isGameFound = false;

        //loop through list to see if any platform matches
        for (Game game : data.getGameOnlyList()) {
            if (game.getGamePlatform().equals(platform)) {
                //print details attached to the platform
                System.out.println(game.toString());
                isGameFound = true;
            }
        }

        // if no game is found, print a message
        if (!isGameFound) {
            System.out.println("No game found with platform " + platform);
        }
    }

    /**
     * this method updates a certain player's record
     * it gets the rank of the player from the user as an input and prompts the user to input id
     * it error checks for all invalid inputs for all cases(id errors, selection errors, input errors for the three options)
     * it uses a switch statement to update the player's information
     * it will change either the player's name, record, or rank
     * invalid inputs will print an error message and ask the user to enter a valid input
     * it will return the user to the menu if any of the input are invalid.
     *
     */
    private static void menuUpdatePlayerRecord() {

        //print out available player IDs
        System.out.println("Available player IDs:");
        for (String playerID : data.PlayerID_HS) {
            System.out.println(playerID);
        }

        //make a new string variable to store the user's input
        String playerID = "";
        //use flag to check if input is valid
        boolean validInput = false;
        //loop until the user enters a valid input
        while (!validInput) {
            //check for exceptions(if user enters a non-integer or a number that is not 5 digits)
            try {
                System.out.println("Enter the ID of the player you want to update:");
                playerID = scanner.nextLine();

                // if it is an integer, check 5 digits long if not throw exception
                if (playerID.length() != 5 || !playerID.matches("[0-9]+")) {
                    throw new NumberFormatException();
                }

                validInput = true;
                //if input is invalid, print message
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a 5 digit number.");
            }
        }
        // create a player object to store the player to update
        Player playerToUpdate = null;
        //loop through the list to find the player to update
        for (GameAndPlayer gameAndPlayer : data.getGameAndPlayerList()) {
            //if the users input is the same as the player id in the list then store the player in the playerToUpdate variable for updating
            if (gameAndPlayer.getPlayer().getPlayerID().equals(playerID)) {
                playerToUpdate = gameAndPlayer.getPlayer();
                break;
            }
        }
        //if no player found with the id, print a message and return to the menu
        if (playerToUpdate == null) {
            System.out.println("No player found with ID " + playerID);
            return;
        }





        // prompt the user to select a certain to update
        System.out.println("What information do you want to update? Please enter a digit 1,2, or 3");
        System.out.println("1. Player name");
        System.out.println("2. Player record");
        System.out.println("3. Player rank");
        //set a flag for error checking
        boolean validChoice = false;
        //create an integer variable to store the user's choice
        int choice = 0;
        //loop continues until the user enters a valid input
        while (!validChoice) {
            try {
                // get the user's choice
                choice = Integer.parseInt(scanner.nextLine());

                // check if the choice is 1, 2, or 3
                if (choice < 1 || choice > 3) {
                    throw new IllegalArgumentException();
                }

                validChoice = true;
                //catch if input is invalid, if user enters a non number or a number that is not 1,2, or 3  or null
                //prints an error message and asks the user to enter a valid input
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter 1,2, or 3.");
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid input. Please enter 1, 2, or 3.");
            }
        }



        //use a switch statement to update the player's information
        switch (choice) {


            //changing the name of the ID
            case 1:
                //create a flag for error checking
                boolean validName = false;
                //loop until the user enters a valid name
                while (!validName) {
                    //prompt the user to enter a new name
                    try {
                        System.out.println("Enter the new player name:");
                        String newName = scanner.nextLine();
                        //if the user enters nothing throw an exception
                        if (newName == null) {
                            throw new IllegalArgumentException();
                        }
                        //if the user enters a name that is not all letters throw an exception
                        for (char c : newName.toCharArray()) {
                            if (!Character.isLetter(c)) {
                                throw new IllegalArgumentException();
                            }
                        }
                        //if the user enters a valid name, update the player's name and set the flag to true
                        playerToUpdate.setPlayerName(newName);
                        validName = true;
                    } catch (IllegalArgumentException e) {
                        //print a message if any of the exceptions are thrown
                        System.out.println("Invalid input. Please enter a name consisting of only letters.");
                    }
                }
                break;



                //for record changing true or false
            case 2:
                //create a flag for error checking
                boolean validRecord = false;
                //use a loop to repeat until the user enters a valid record
                while (!validRecord) {
                    //prompt the user to enter a new record
                    try {
                        System.out.println("Enter the new player record (true/false):");
                        String input = scanner.nextLine().trim().toLowerCase();
                        //if the user enters something other than true or false, throw an exception
                        if (!input.equals("true") && !input.equals("false")) {
                            throw new IllegalArgumentException();
                        }
                        //if the user enters a valid record, update the player's record and set the flag to true which will exit the loop
                        boolean newRecord = Boolean.parseBoolean(input);
                        playerToUpdate.setPlayerRecord(newRecord);
                        validRecord = true;
                        //if the user enters an invalid record, print a message
                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid input. Please enter true or false.");
                    }
                }
                break;





            //Rank changing, check if rank is already taken
            case 3:
                //use a flag for error checking
                boolean validRank = false;
                //error check if the input is not a valid number
                while (!validRank) {
                    try {
                        //ask the user to enter a new rank
                        System.out.println("Enter the new player rank:");
                        String input = scanner.nextLine();
                        //if the user enters nothing, throw an exception
                        if (input == null) {
                            throw new IllegalArgumentException();
                        }
                        //if the user enters a rank that is already taken, throw an exception
                        int newRank = Integer.parseInt(input);
                        //loop through the list to check if the rank is already taken
                        for (GameAndPlayer gameAndPlayer : data.getGameAndPlayerList()) {
                            if (gameAndPlayer.getPlayer().getPlayerRank() == newRank) {
                                throw new IllegalArgumentException();
                            }
                        }
                        //if the user enters a valid rank, update the player's rank and set the flag to true to exit the loop
                        playerToUpdate.setPlayerRank(newRank);
                        validRank = true;
                        //if the user enters an invalid rank, print a message
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input. Please enter a number.");
                        //if the user enters a rank that is already taken, print a message
                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid input. Another user is already of that rank or input is null. Please enter an available rank.");
                    }
                }
                break;
        }




        //if the user's choice is valid, print a message saying the player's information was updated successfully
        System.out.println("Player  information updated successfully.");
    }
    private static void menuSave() {
        String filename;
        File file;
        do {
            do {
                System.out.println("Enter a filename: ");
                filename = scanner.nextLine().trim();
            } while (filename.isEmpty());
            file = new File(filename);
        }while (!file.exists() && !file.canWrite());

        if(FileSaver.save(file, data)){
            System.out.printf("Saved to file %s%n", file);
        }else {
            System.err.printf("Failed to save to file %s%n", file);
        }
    }

    private static void menuLoad() {
        String filename;
        File file;
        do {
            do {
                System.out.println("Enter a filename: ");
                filename = scanner.nextLine().trim();
            } while (filename.isEmpty());
            file = new File(filename);
        }while (!file.exists() || !file.canRead());
        menuLoad(file);
    }

    private static void menuLoad(File file){
        Data data = FileLoader.load(file);
        if(data == null){
            System.err.printf("Failed to load data from file %s%n", file);
        }else {
            System.err.printf("Loaded data from file %s%n", file);
            Menu.data = data;
        }

    }

}
