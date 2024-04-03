package ca.ucalgary.hata.cpsc233w24demo3; /**
 /**
 * Demo 2 of the E-SPORTS TRACKER
 * Tutorial 14(All three of us)
 * John Vu 30204314
 * Hamza Ata 30227411
 * Martin Van 10130563
 * 03/20/2024
 *
 */

import ca.ucalgary.hata.cpsc233w24demo3.comparators.GameAndPlayerComparator;
import ca.ucalgary.hata.cpsc233w24demo3.comparators.GameComparator;
import ca.ucalgary.hata.cpsc233w24demo3.comparators.PlayerComparator;
import ca.ucalgary.hata.cpsc233w24demo3.objects.Game;
import ca.ucalgary.hata.cpsc233w24demo3.objects.GameAndPlayer;
import ca.ucalgary.hata.cpsc233w24demo3.objects.Player;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;


public class Data {

    //initializing 3 Arraylists (1. game and player data 2. game only 3. player only)
    private    ArrayList<GameAndPlayer> gameAndPlayerList;
    private    ArrayList<Game> gameOnlyList;
    private    ArrayList<Player> playerOnlyList;
    // initializing 2 hashmaps (1. game and version 2. Player name and player ID)
    protected HashMap<Double,String> game_versionList_HM;
    private    HashMap<String, String> PlayerID_HM;
    //initializing a Hashset for a unique player ID
    protected HashSet<String> PlayerID_HS;

    public Data(){

        gameAndPlayerList = new ArrayList<>();
        gameOnlyList = new ArrayList<>();
        playerOnlyList = new ArrayList<>();
        // initializing 2 hashmaps (1. game and version 2. Player name and player ID)
        game_versionList_HM = new HashMap<>();
        PlayerID_HM = new HashMap<>();
        //initializing a Hashset for a unique player ID
        PlayerID_HS = new HashSet<>();
    }




    /**
     * This function uses all arraylists, Hashmaps and Hashlists to store player and game data
     * it stores player and game data
     * game only data
     * and player only data
     */
    public  boolean StoreNewGame(String gameName, String gamePlatform, int gamePlatformType, double gameVersion, String playerName, boolean playerRecord, String playerID, int playerRank) {



        if(!checkExistGame(gameName,gameVersion, playerName, playerID , gameAndPlayerList))
        {
            Game game = new Game(gameName, gamePlatform, gamePlatformType, gameVersion);
            Player player = new Player(playerName, playerRecord, playerID, playerRank);
            GameAndPlayer gameAndPlayer = new GameAndPlayer(game, player);


            gameOnlyList.add(game);
            playerOnlyList.add(player);
            gameAndPlayerList.add(gameAndPlayer);
            game_versionList_HM.put(gameVersion, gameName);
            PlayerID_HM.put(playerID, playerName);
            PlayerID_HS.add(playerID);


            // Prints all the information
            System.out.println("Added new player and game:");
            System.out.println("Game Name: " + gameName);
            System.out.println("Game Platform: " + gamePlatform);
            System.out.println("Game Platform Type: " + gamePlatformType);
            System.out.println("Game Version: " + gameVersion);
            System.out.println("Player Name: " + playerName);
            System.out.println("Player Record: " + playerRecord);
            System.out.println("Player ID: " + playerID);
            System.out.println("Player Rank: " + playerRank);

            // Print the contents of the ArrayLists,HashMaps and HashSet
            // Print gameAndPlayerList
            System.out.println("Game and player list:");
            gameAndPlayerList.sort(new GameAndPlayerComparator());
            for (GameAndPlayer allGameAndPlayer : gameAndPlayerList) {
                System.out.println(allGameAndPlayer.toString());
            }

            // Print gameOnlyList
            System.out.println("Game only list:");
            gameOnlyList.sort(new GameComparator());
            for (Game gameOnly : gameOnlyList) {
                System.out.println(gameOnly.toString());
            }

            // Print playerOnlyList
            System.out.println("Player only list:");
            playerOnlyList.sort(new PlayerComparator());
            for (Player playerOnly : playerOnlyList) {
                System.out.println(playerOnly.toString());
            }
            // Print game_versionList_HM
            System.out.println("Game and its version hashmap: ");
            for (Map.Entry<Double, String> entry : game_versionList_HM.entrySet()) {
                System.out.println((entry.getKey().toString()) + " -> " + entry.getValue().toString());
            }

            // Print Player and ID_HashMap
            System.out.println("Player and its ID hashmap: ");
            for (Map.Entry<String,String> entry : PlayerID_HM.entrySet()) {
                System.out.println(entry.getKey().toString() + " -> " + entry.getValue().toString());
            }

            // Print PlayerID_HashSet
            System.out.println("The unique 5 digit player ID in the Hashset: ");
            for (String playerID_HS : PlayerID_HS)
            {
                System.out.println(playerID_HS.toString());
            }

            return true;
        }
        else {

            return false;
        }
    }

    /**
     * this function checks if a game and game version exits in record
     * */
    public  boolean checkExistGame(String name, double version, String playerName, String playerID, ArrayList<GameAndPlayer> gameAndPlayerList) {

        for (GameAndPlayer a:  gameAndPlayerList)
        {
            boolean gameCount = false;
            boolean versionCount = false;
            boolean playerNameCount = false;
            boolean playerIDCount = false;
            if (name.equals(a.getGame().getGameName()))
            {
                gameCount = true;
            }
            if (version == (a.getGame().getGameVersion()))
            {
                versionCount = true;
            }
            if (playerName.equals(a.getPlayer().getPlayerName()))
            {
                playerNameCount = true;
            }
            if (playerID.equals(a.getPlayer().getPlayerID()))
            {
                playerIDCount = true;
            }
            if (gameCount && versionCount && playerNameCount && playerIDCount)
            {
                return true;
            }

        }
        return false;

    }


    public  boolean SelectGame(String gameID) {
        System.out.println("Game selected successfully!");
        return true;
    }


    public  ArrayList<GameAndPlayer> getGameAndPlayerList() {
        return gameAndPlayerList;
    }


    /**
     * this function returns a hashmap of games and their player counts
     * initializes a hashmap called gameCount
     * uses a for loop to loop through the gamePLayerList
     * stores the game name in the key and the player count in the value
     * getOrDefault is used to get the value of the key if it exists or return 0 if it does not
     * @return gameCount which is a hashmap of games and their player counts
     * https://www.geeksforgeeks.org/hashmap-getordefaultkey-defaultvalue-method-in-java-with-examples/ for getordefault
     */
    public  HashMap<String, Integer> getGamesWithPlayerCounts() {
        //initializing a hashmap called gameCount
        HashMap<String, Integer> gameCount = new HashMap<>();
        //loop through list of players
        for (GameAndPlayer game : gameAndPlayerList) {
            //store the game name in the key and the player count in the value
            String gameName =  (String) game.getGame().getGameName();
            //get the value of the key if it exists or return 0 if it does not
            //if the key exists then add 1 to the value and defualt it to 0 if it does not exist
            gameCount.put(gameName, gameCount.getOrDefault(gameName, 0) + 1);
        }
        return gameCount;
    }

    /**
     * this method returns a list of games
     * @return gameOnlyList
     */
    public  ArrayList<Game> getGameOnlyList() {
        return gameOnlyList;
    }

    /**
     * this method returns a list of players
     * @return playerOnlyList
     */
    public  ArrayList<Player> getPlayerOnlyList() {

        return playerOnlyList;
    }

    /**
     * This function returns a hashmap of player names and their ranks
     * initializes a hashmap called playerRanks
     * uses a for loop to loop through the playerOnlyList
     * storing the player name in the key and their rank in the value
     * @return playerRanks which is a hashmap of player names and their ranks
     */
    public  HashMap<Integer, String> getTopPLayers() {
        //created a hashmap to store the player name and their rank
        HashMap<Integer, String> playerRanks = new HashMap<>();
        //loop through the playerOnlyList and store the player name and their rank in the hashmap
        for (Player player : playerOnlyList) {
            //then store the player name and their rank in the hashmaps key and value
            String playerName = player.getPlayerName();
            int playerRank = player.getPlayerRank();
            playerRanks.put(playerRank,playerName );
        }
        //return the hashmap
        return playerRanks;
    }

    /**
     * This function clears all the data from the arraylists and hashmaps
     * clears the gamePLayerList, gameOnlyList, playerOnlyList, game_versionList_HM, PlayerID_HM, PlayerID_HS
     */
    public  void clearData() {
        gameAndPlayerList.clear();
        gameOnlyList.clear();
        playerOnlyList.clear();
        game_versionList_HM.clear();
        PlayerID_HM.clear();
        PlayerID_HS.clear();

    }

    public  ArrayList<Player> getNamefromlist() {
        return playerOnlyList;

    }

    /**
     * This function is used to delete a specific player. Accessed by menuRemovePlayer() in Menu.class.
     * Creates a copy of gamePlayerList.
     * Initializes a boolean flag, so it can print either the player and ID does not exist/info was deleted successfully.
     * Loops through the copy of the gamePlayerList and checks:
     * if the name and ID exists it will use that index and delete it in the original gamePlayerList
     * if not then it will make the boolean flag false and say the player and ID does not exist
     */
    public  void deleteSpecificPlayer(String name, String id) {

        //creating a copy of gamePlayerList as another ArrayList
        ArrayList<GameAndPlayer> copyOfList = new ArrayList<>(gameAndPlayerList);
        //initializing a boolean
        boolean del = false;
        //looping through the copy of the list but deleting the object array in the orignal gamePlayerList using copy arralist's index
        for (GameAndPlayer a: copyOfList)
        {
            if (name.equals(a.getPlayer().getPlayerName()) && id.equals(a.getPlayer().getPlayerID()))
            {
                gameAndPlayerList.remove(a);
                del = true;
            }

        }
        if (del == false)
        {
            //if boolean is false means nothing was deleted
            System.out.println("The player ID and player rank you mentioned does not exist in the record");
        }
        else if (del == true) {
            //if boolean is true means a player record was deleted
            System.out.println("The player information has been deleted");
        }

    }
}
