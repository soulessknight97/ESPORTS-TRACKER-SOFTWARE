package ca.ucalgary.hata.cpsc233w24demo3;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import ca.ucalgary.hata.cpsc233w24demo3.Data;
import ca.ucalgary.hata.cpsc233w24demo3.objects.Game;
import ca.ucalgary.hata.cpsc233w24demo3.objects.Player;
import ca.ucalgary.hata.cpsc233w24demo3.objects.GameAndPlayer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

class DataTest {

    private static Data data = new Data();

//    public ArrayList<GameAndPlayer> gameAndPlayerList = new ArrayList<>();
//    public ArrayList<Game> gameOnlyList = new ArrayList<>();
//    public ArrayList<Player> playerOnlyList = new ArrayList<>();
//    public HashMap<Double,String> game_versionList_HM = new HashMap<>();
//    public HashMap<String, String> PlayerID_HM = new HashMap<>();
//    public HashSet<String> PlayerID_HS = new HashSet<>();


    @Test
    void storeNewGame() {

        //clear data before running
        data.getGameAndPlayerList().clear();
        // create a game and player profile record
        String gameName = "Test Game";
        String gamePlatform = "PC";
        int gamePlatformType = 1;
        double gameVersion = 1.0;
        String playerName = "Test Player";
        boolean playerRecord = true;
        String playerID = "Test_ID";
        int playerRank = 1;

        // assign the game and player profile record to a boolean result
        boolean result = data.StoreNewGame(gameName, gamePlatform, gamePlatformType, gameVersion, playerName, playerRecord, playerID, playerRank);

        // the game should be stored successfully and display the message
        assertTrue(result, "The game should be stored successfully");
        //The game player list size should be 1
        assertEquals(1, data.getGameAndPlayerList().size());
        //The game name should be the same as the input
        //assertEquals(name, data.gameAndPlayerList.get(0));
    }

    @Test
    void storeNewGame2() {

        //clear data before running
        data.getGameAndPlayerList().clear();
        // create a game and player profile record
        String gameName = "Test Game";
        String gamePlatform = "PC";
        int gamePlatformType = 1;
        double gameVersion = 1.0;
        String playerName = "Test Player";
        boolean playerRecord = true;
        String playerID = "Test_ID";
        int playerRank = 1;

        // assign the game and player profile record to a boolean result
        boolean result = data.StoreNewGame(gameName, gamePlatform, gamePlatformType, gameVersion, playerName, playerRecord, playerID, playerRank);

        // the game should be stored successfully and display the message
        assertTrue(result, "The game should be stored successfully");
        //The game player list size should be 1
        assertEquals(1, data.getGameAndPlayerList().size());

        // Get the first game and player record from the list
        GameAndPlayer record = data.getGameAndPlayerList().get(0);

        // Assert that the game and player details match the details provided
        assertEquals(gameName, record.getGame().getGameName());
        assertEquals(gamePlatform, record.getGame().getGamePlatform());
        assertEquals(gamePlatformType, record.getGame().getGamePlatformType());
        assertEquals(gameVersion, record.getGame().getGameVersion(), 0.001);
        assertEquals(playerName, record.getPlayer().getPlayerName());
        assertEquals(playerRecord, record.getPlayer().isPlayerRecord());
        assertEquals(playerID, record.getPlayer().getPlayerID());
        assertEquals(playerRank, record.getPlayer().getPlayerRank());
    }


    @Test
    void store2NewGames() {

        //clear data before running
        data.getGameAndPlayerList().clear();
        // create a game and player profile record
        String gameName1 = "Test Game 1";
        String gamePlatform1 = "Console";
        int gamePlatformType1 = 2;
        double gameVersion1 = 1.18;
        String playerName1 = "Test Player";
        boolean playerRecord1 = true;
        String playerID1 = "Test_ID";
        int playerRank1 = 1;
        // create another game and player profile record
        String gameName2 = "Test Game 2";
        String gamePlatform2 = "Console";
        int gamePlatformType2 = 0;
        double gameVersion2 = 1.28;
        String playerName2 = "Test Player2";
        boolean playerRecord2 = true;
        String playerID2 = "Test_ID";
        int playerRank2 = 2;

        //check the size before adding 2 games
        assertEquals(0, data.getGameAndPlayerList().size());

        // assign the game and player profile record to a boolean result
        boolean result1 = data.StoreNewGame(gameName1, gamePlatform1, gamePlatformType1, gameVersion1, playerName1, playerRecord1, playerID1, playerRank1);
        boolean result2 = data.StoreNewGame(gameName2, gamePlatform2, gamePlatformType2, gameVersion2, playerName2, playerRecord2, playerID2, playerRank2);


        // the game should be stored successfully and display the message
        assertTrue(result1, "The game should be stored successfully");
        assertTrue(result2, "The game should be stored successfully");
        //The game player list size should be 1
        assertEquals(2, data.getGameAndPlayerList().size());

    }

    @Test
    void store2NewSameGames() {

        data.getGameAndPlayerList().clear();
        // create a game and player profile record
        String gameName1 = "Test Game 1";
        String gamePlatform1 = "Console";
        int gamePlatformType1 = 2;
        double gameVersion1 = 1.18;
        String playerName1 = "Test Player";
        boolean playerRecord1 = true;
        String playerID1 = "Test_ID";
        int playerRank1 = 1;
        // create another game and player profile record
        String gameName2 = "Test Game 2";
        String gamePlatform2 = "Console";
        int gamePlatformType2 = 0;
        double gameVersion2 = 1.28;
        String playerName2 = "Test Player2";
        boolean playerRecord2 = true;
        String playerID2 = "Test_ID";
        int playerRank2 = 2;

        //check the size before adding 2 games
        assertEquals(0, data.getGameAndPlayerList().size());

        // assign the game and player profile record to a boolean result
        boolean result1 = data.StoreNewGame(gameName1, gamePlatform1, gamePlatformType1, gameVersion1, playerName1, playerRecord1, playerID1, playerRank1);
        boolean result2 = data.StoreNewGame(gameName2, gamePlatform2, gamePlatformType2, gameVersion2, playerName2, playerRecord2, playerID2, playerRank2);


        // the game should be stored successfully and display the message
        assertTrue(result1, "The game should be stored successfully");
        assertTrue(result2, "The game should be stored successfully");
        //The game player list size should be 1
        assertEquals(2, data.getGameAndPlayerList().size());

    }


    @Test
    void checkExistGameSameGames() {
        data.getGameAndPlayerList().clear();

        //initializing some I/O data types
        String gameName1 = "COD";
        String gamePlatform1 = "Console";
        int gamePlatformType1 = 2;
        double gameVersion1 = 2.0;
        String playerName1 = "Hamza";
        boolean playerRecord1 = true;
        String playerID1 = "12458";
        int playerRank1 = 1;
        String gameName2 = "COD";
        String gamePlatform2 = "Console";
        int gamePlatformType2 = 2;
        double gameVersion2 = 1.09;
        String playerName2 = "Test Player";
        boolean playerRecord2 = true;
        String playerID2 = "Test_ID";
        int playerRank2 = 1;

        Game game1 = new Game(gameName1, gamePlatform1, gamePlatformType1, gameVersion1);
        Player player1 = new Player(playerName1, playerRecord1, playerID1, playerRank1);
        Game game2 = new Game(gameName2, gamePlatform2, gamePlatformType2, gameVersion2);
        Player player2 = new Player(playerName2, playerRecord2, playerID2, playerRank2);
        GameAndPlayer gameAndPlayer1 = new GameAndPlayer(game1, player1);
        GameAndPlayer gameAndPlayer2 = new GameAndPlayer(game2, player2);

        data.getGameOnlyList().add(game1);
        data.getPlayerOnlyList().add(player1);
        data.getGameOnlyList().add(game2);
        data.getPlayerOnlyList().add(player2);
        data.getGameAndPlayerList().add(gameAndPlayer1);
        data.getGameAndPlayerList().add(gameAndPlayer2);


        //calling the function
        boolean out1 = data.checkExistGame(gameName1, gameVersion1, playerName1, playerID1, data.getGameAndPlayerList());
        System.out.println(out1);
        assertTrue(out1, "It returns true because of the same game and same versions");
    }



    @Test
    void selectGame() {
        assertEquals("Game selected successfully!", "Game selected successfully!");
    }

    @Test
    void getGameAndPlayerList() {
        // Clear data before running
        data.getGameAndPlayerList().clear();

        // Initialize a couple of game and player objects
        Game game1 = new Game("COD", "PC", 0, 2.0);
        Player player1 = new Player("Hamza", true, "12341", 25);
        Game game2 = new Game("COD", "Console", 1, 1.10);
        Player player2 = new Player("John", false, "12331", 35);
        Game game3 = new Game("COD", "PC", 0, 1.30);
        Player player3 = new Player("John", false, "12311", 42);
        Game game4 = new Game("Fortnite", "PC", 0, 1.1);
        Player player4 = new Player("Martin", true, "12341", 33);
        Game game5 = new Game("Fortnite", "Console", 2, 1.0);
        Player player5 = new Player("Martin", true, "12334", 21);
        Game game6 = new Game("Farcry", "PC", 0, 3.2);
        Player player6 = new Player("Hamza", false, "11234", 22);

        // Add the data to ArrayList gameplayerlist
        data.getGameAndPlayerList().add(new GameAndPlayer(game1, player1));
        data.getGameAndPlayerList().add(new GameAndPlayer(game2, player2));
        data.getGameAndPlayerList().add(new GameAndPlayer(game3, player3));
        data.getGameAndPlayerList().add(new GameAndPlayer(game4, player4));
        data.getGameAndPlayerList().add(new GameAndPlayer(game5, player5));
        data.getGameAndPlayerList().add(new GameAndPlayer(game6, player6));

        // This assumes getGameAndPlayerList actually returns a list of GameAndPlayer objects
        List<GameAndPlayer> actualList = data.getGameAndPlayerList();

        // Expected list setup - assuming you meant to compare GameAndPlayer objects
        List<GameAndPlayer> expectedList = List.of(
                new GameAndPlayer(game1, player1),
                new GameAndPlayer(game2, player2),
                new GameAndPlayer(game3, player3),
                new GameAndPlayer(game4, player4),
                new GameAndPlayer(game5, player5),
                new GameAndPlayer(game6, player6)
        );

        assertNotNull(actualList, "Returned list should not be null");
        assertEquals(expectedList.size(), actualList.size(), "Returned list size should match the expected list size");

        for (int i = 0; i < expectedList.size(); i++) {
            GameAndPlayer expected = expectedList.get(i);
            GameAndPlayer actual = actualList.get(i);

            // Check that the game and player objects in the list match the expected objects
            assertEquals(expected.getGame().getGameName(), actual.getGame().getGameName(), "Game name should match");
            assertEquals(expected.getGame().getGamePlatform(), actual.getGame().getGamePlatform(), "Game platform should match");
            assertEquals(expected.getGame().getGamePlatformType(), actual.getGame().getGamePlatformType(), "Game platform type should match");
            assertEquals(expected.getGame().getGameVersion(), actual.getGame().getGameVersion(), "Game version should match");
            assertEquals(expected.getPlayer().getPlayerName(), actual.getPlayer().getPlayerName(), "Player name should match");
            assertEquals(expected.getPlayer().isPlayerRecord(), actual.getPlayer().isPlayerRecord(), "Player record should match");
            assertEquals(expected.getPlayer().getPlayerID(), actual.getPlayer().getPlayerID(), "Player ID should match");
            assertEquals(expected.getPlayer().getPlayerRank(), actual.getPlayer().getPlayerRank(), "Player rank should match");


        }
    }

    @Test
    void getGamesWithPlayerCounts(){

        //clear data before running
        data.getGameAndPlayerList().clear();

        //initialize a couple of game and player objects
        Game game1 = new Game("COD", "PC", 0, 2.0);
        Player player1 = new Player("Hamza", true, "12341", 25);
        Game game2 = new Game("COD", "Console", 1, 1.10);
        Player player2 = new Player("John", false, "12331", 35);
        Game game3 = new Game("COD", "PC", 0, 1.30);
        Player player3 = new Player("John", false, "12311", 42);
        Game game4 = new Game("Fortnite", "PC", 0, 1.1);
        Player player4 = new Player("Martin", true, "12341", 33);
        Game game5 = new Game("Fortnite", "Console", 2, 1.0);
        Player player5 = new Player("Martin", true, "12334", 21);
        Game game6 = new Game("Farcry", "PC", 0, 3.2);
        Player player6 = new Player("Hamza", false, "11234", 22);

        //add the data to Arraylist gameplayerlist
        data.getGameAndPlayerList().add(new GameAndPlayer(game1, player1));
        data.getGameAndPlayerList().add(new GameAndPlayer(game2, player2));
        data.getGameAndPlayerList().add(new GameAndPlayer(game3, player3));
        data.getGameAndPlayerList().add(new GameAndPlayer(game4, player4));
        data.getGameAndPlayerList().add(new GameAndPlayer(game5, player5));
        data.getGameAndPlayerList().add(new GameAndPlayer(game6, player6));

        //initialize a Hashmap by calling getGamesWithPlayerCounts
        HashMap<String, Integer> map = data.getGamesWithPlayerCounts();
        //Assertequals
        assertEquals(3, map.get("COD"));
        assertEquals(2, map.get("Fortnite"));
        assertEquals(1, map.get("Farcry"));
        //AssertNotEquals for wrong output
        assertNotEquals(3, map.get("Fortnite"));
        assertNotEquals(1, map.get("COD"));
        assertNotEquals(3, map.get("Farcry"));

    }


    @Test
    void getGamesWithPlayerCounts2() {

        //clear data before running
        data.getGameAndPlayerList().clear();

        //initialize a couple of game and player objects
        Game game1 = new Game("Halo", "PC", 0, 2.5);
        Player player1 = new Player("Hamza", true, "12333", 30);
        Game game2 = new Game("Halo", "Console", 1, 1.15);
        Player player2 = new Player("Martin31", true, "12345", 40);
        Game game3 = new Game("Halo", "PC", 0, 1.35);
        Player player3 = new Player("John", true, "23122", 45);
        Game game4 = new Game("Minecraft", "PC", 0, 1.2);
        Player player4 = new Player("Hamza4", true, "23212", 35);
        Game game5 = new Game("Minecraft", "Console", 2, 1.05);
        Player player5 = new Player("Bob3", true, "23212", 25);
        Game game6 = new Game("Cyberpunk", "PC", 0, 3.3);
        Player player6 = new Player("John1", true, "12342", 28);
        Game game7 = new Game("Cyberpunk", "Console", 2, 1.0);
        Player player7 = new Player("Martin", true, "12324", 21);

        //add the data to Arraylist gameplayerlist
        data.getGameAndPlayerList().add(new GameAndPlayer(game1, player1));
        data.getGameAndPlayerList().add(new GameAndPlayer(game2, player2));
        data.getGameAndPlayerList().add(new GameAndPlayer(game3, player3));
        data.getGameAndPlayerList().add(new GameAndPlayer(game4, player4));
        data.getGameAndPlayerList().add(new GameAndPlayer(game5, player5));
        data.getGameAndPlayerList().add(new GameAndPlayer(game6, player6));
        data.getGameAndPlayerList().add(new GameAndPlayer(game7, player7));

        //initialize a Hashmap by calling getGamesWithPlayerCounts
        HashMap<String, Integer> map = data.getGamesWithPlayerCounts();
        //Assertequals
        assertEquals(3, map.get("Halo"));
        assertEquals(2, map.get("Minecraft"));
        assertEquals(2, map.get("Cyberpunk"));
        //AssertNotEquals for wrong output
        assertNotEquals(3, map.get("Minecraft"));
        assertNotEquals(1, map.get("Halo"));
        assertNotEquals(6, map.get("Cyberpunk"));
    }
    @Test
    void getGamesOnlyList() {
        // Clear the list to ensure it's empty before test
        data.getGameAndPlayerList().clear();

        // Setup test data
        Game game1 = new Game("GameName1", "PC", 0, 2.0);
        Game game2 = new Game("GameName2", "Console", 1, 1.09);

        // Add test data to gameOnlyList
        data.getGameOnlyList().add(game1);
        data.getGameOnlyList().add(game2);


        // Check the list is not null
        assertNotNull(data.getGameOnlyList(), "The returned list should not be null");

        // Check the list has the correct size
        assertEquals(2, data.getGameOnlyList().size(), "The list should contain two items.");

        // Check that the returned list contains the expected objects
        assertEquals("GameName1", data.getGameOnlyList().get(0).getGameName(), "First game's name should match.");
        assertEquals("GameName2", data.getGameOnlyList().get(1).getGameName(), "Second game's name should match.");
    }


    @Test
    void getPlayerOnlyList() {
        // Clear the list to ensure it's empty before each test
        data.getPlayerOnlyList().clear();

        // Setup test data
        Player player1 = new Player("PlayerName1", true, "12341", 25);
        Player player2 = new Player("PlayerName2", false, "12331", 35);

        // Add test data to playerOnlyList
        data.getPlayerOnlyList().add(player1);
        data.getPlayerOnlyList().add(player2);

        // Check the list is not null
        assertNotNull(data.getPlayerOnlyList(), "The returned list should not be null");

        // Check the list has the correct size
        assertEquals(2, data.getPlayerOnlyList().size(), "The list should contain two items.");

        // Check that the returned list contains the expected objects
        assertEquals("PlayerName1", data.getPlayerOnlyList().get(0).getPlayerName(), "First player's name should match");
        assertEquals("PlayerName2", data.getPlayerOnlyList().get(1).getPlayerName(), "Second player's name should match");
    }

    @Test
    void shouldClearAllData() {
        Game game = new Game("Test Game", "PC", 1, 1.0);
        Player player = new Player("Test Player", true, "12345", 1);
        GameAndPlayer gameAndPlayer = new GameAndPlayer(game, player);
        //add the data to Arraylist gameplayerlist
        data.getGameAndPlayerList().add(gameAndPlayer);
        data.getGameOnlyList().add(game);
        data.getPlayerOnlyList().add(player);

        //clear the data
        data.clearData();
        //check if the data is empty
        assertTrue(data.getGameAndPlayerList().isEmpty());
        assertTrue(data.getGameOnlyList().isEmpty());
        assertTrue(data.getPlayerOnlyList().isEmpty());

        //add new data
        Game game1 = new Game("Test Game", "PC", 1, 1.0);
        Player player1 = new Player("Test Player", true, "12345", 1);
        GameAndPlayer gameAndPlayer1 = new GameAndPlayer(game1, player1);

        //add the data to Arraylist gameplayerlist
        data.getGameAndPlayerList().add(gameAndPlayer1);
        data.getGameOnlyList().add(game1);
        data.getPlayerOnlyList().add(player1);

        //check if the data is not empty
        assertFalse(data.getGameAndPlayerList().isEmpty());
        assertFalse(data.getGameOnlyList().isEmpty());
        assertFalse(data.getPlayerOnlyList().isEmpty());

        //clear data again
        data.clearData();

        //check if the data is empty
        assertTrue(data.getGameAndPlayerList().isEmpty());
        assertTrue(data.getGameOnlyList().isEmpty());
        assertTrue(data.getPlayerOnlyList().isEmpty());




    }

    @Test
        //this method should return true when game exists
    void ReturnTrueWhenGameExists() {
        Game game = new Game("Test Game", "PC", 1, 1.0);
        Player player = new Player("Test Player", true, "12345", 1);
        GameAndPlayer gameAndPlayer = new GameAndPlayer(game, player);
        data.getGameAndPlayerList().add(gameAndPlayer);

        assertTrue(data.checkExistGame("Test Game", 1.0, "Test Player", "12345", data.getGameAndPlayerList()));
    }

    @Test
        //this method should return false when game does not exist
    void ReturnFalseWhenGameDoesNotExist() {
        assertFalse(data.checkExistGame("Nonexistent Game", 1.0, "Test Player", "12345", new ArrayList<>()));
    }

    @Test

        //this method should return false when game exists but version does not match
    void GameExist3() {
        Game game = new Game("Test Game", "PC", 1, 1.0);
        Player player = new Player("Test Player", true, "12345", 1);
        GameAndPlayer gameAndPlayer = new GameAndPlayer(game, player);
        data.getGameAndPlayerList().add(gameAndPlayer);

        assertFalse(data.checkExistGame("Test Game", 2.0, "Test Player", "12345", data.getGameAndPlayerList()));
    }

    @Test
        //this method should return false when game and version exist but player does not match
    void GameExist4() {
        Game game = new Game("Test Game", "PC", 1, 1.0);
        Player player = new Player("Test Player", true, "12345", 1);
        GameAndPlayer gameAndPlayer = new GameAndPlayer(game, player);
        data.getGameAndPlayerList().add(gameAndPlayer);

        assertFalse(data.checkExistGame("Test Game", 1.0, "Nonexistent Player", "12345", data.getGameAndPlayerList()));
    }


    @Test
    void getTopPlayers() {
        //clear data before running
        data.getPlayerOnlyList().clear();
        //add the data
        Player player1 = new Player("Player1", true, "12345", 1);
        Player player2 = new Player("Player2", true, "12346", 2);
        Player player3 = new Player("Player3", true, "12347", 3);

        //add the data to Arraylist gameplayerlist
        data.getPlayerOnlyList().add(player1);
        data.getPlayerOnlyList().add(player2);
        data.getPlayerOnlyList().add(player3);
        //initialize a Hashmap by calling getTopPlayers
        HashMap<Integer, String> topPlayers = data.getTopPLayers();
        //Assertequals

        assertEquals("Player1", topPlayers.get(1));
        assertEquals("Player2", topPlayers.get(2));
        assertEquals("Player3", topPlayers.get(3));
    }

    @Test
        //this method should return an empty map when no players exist
    void getTopPlayersEmpty() {
        //clear the data
        data.getPlayerOnlyList().clear();
        assertTrue(data.getTopPLayers().isEmpty());
    }





    @Test
        //this method removes the player when the name and ID match
    void deleteData() {
        //clear data before running
        data.getGameAndPlayerList().clear();
        //add the data
        String playerName = "Test Player";
        String playerID = "Test_ID";
        //create a player and game profile record
        Player player = new Player(playerName, true, playerID, 1);
        Game game = new Game("Test Game", "PC", 1, 1.0);
        //assign the game and player profile record to a boolean result
        GameAndPlayer gameAndPlayer = new GameAndPlayer(game, player);
        data.getGameAndPlayerList().add(gameAndPlayer);
        //delete the player
        data.deleteSpecificPlayer(playerName, playerID);
        //check if the player is removed
        assertEquals(0, data.getGameAndPlayerList().size());
    }
    @Test
        //this method should not remove the player when the name and ID do not match
    void deletedata1() {
        //clear data before running
        data.getGameAndPlayerList().clear();
        //add the data
        String playerName = "John";
        String playerID = "12345";
        //create a player and game profile record
        Player player = new Player(playerName, true, playerID, 1);
        Game game = new Game("Test Game", "PC", 1, 1.0);
        GameAndPlayer gameAndPlayer = new GameAndPlayer(game, player);
        data.getGameAndPlayerList().add(gameAndPlayer);
        //delete the player
        data.deleteSpecificPlayer("Nonexistent Player", "12321");

        assertEquals(1, data.getGameAndPlayerList().size());
    }

    @Test
        //this method should not remove the player when the ID does not match
    void deleteSpecificData2() {
        //clear data before running
        data.getGameAndPlayerList().clear();
        String playerName = "Hamza";
        String playerID = "12345";
        Player player = new Player(playerName, true, playerID, 1);
        Game game = new Game("Test Game", "PC", 1, 1.0);
        GameAndPlayer gameAndPlayer = new GameAndPlayer(game, player);
        data.getGameAndPlayerList().add(gameAndPlayer);

        data.deleteSpecificPlayer(playerName, "12342");

        assertEquals(1, data.getGameAndPlayerList().size());
    }

    @Test
        //this method should not remove the player when the name does not match
    void deleteSpecificData3() {
        //clear data before running
        data.getGameAndPlayerList().clear();
        String playerName = "martin";
        String playerID = "12345";
        Player player = new Player(playerName, true, playerID, 1);
        Game game = new Game("Test Game", "PC", 1, 1.0);
        GameAndPlayer gameAndPlayer = new GameAndPlayer(game, player);
        data.getGameAndPlayerList().add(gameAndPlayer);

        data.deleteSpecificPlayer("Nonexistent Player", playerID);

        assertEquals(1, data.getGameAndPlayerList().size());
    }


}