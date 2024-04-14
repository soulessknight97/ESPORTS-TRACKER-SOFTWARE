package ca.ucalgary.hata.cpsc233w24demo3.objects;
/**
 * Demo 2 of the E-SPORTS TRACKER
 * Tutorial 14(All three of us)
 * John Vu 30204314
 * Hamza Ata 30227411
 * Martin Van 10130563
 * 03/20/2024
 */

import java.util.Objects;

public class Player implements Comparable<Player> {
    private String playerName;
    private boolean playerRecord;
    private String playerID;

    private int playerRank;

    public Player(String playerName, boolean playerRecord, String playerID, int playerRank) {
        this.playerName = playerName;
        this.playerRecord = playerRecord;
        this.playerID = playerID;
        this.playerRank = playerRank;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public String getPlayerID() {
        return playerID;
    }

    public void setPlayerID(String playerID) {
        this.playerID = playerID;
    }

    public boolean isPlayerRecord() {
        return playerRecord;
    }

    public void setPlayerRecord(boolean playerRecord) {
        this.playerRecord = playerRecord;
    }

    public int getPlayerRank() {
        return playerRank;
    }

    public void setPlayerRank(int playerRank) {
        this.playerRank = playerRank;
    }

    //For testing
    @Override
    public String toString() {
        return "Player{" +
                "playerName='" + playerName + '\'' +
                ", playerRecord=" + playerRecord +
                ", playerID='" + playerID + '\'' +
                ", playerRank=" + playerRank +
                '}';


    }

    /**
     * @param otherPlayer this is a comparable interface funtion
     *                    this is useful to compare players based on ranks
     * */
    @Override
    public int compareTo(Player otherPlayer) {
        return Integer.compare(this.playerRank, otherPlayer.playerRank);

    }

    /**
     * extends hash code function
     * it uses the hash functions and uses player ID since its a unique field to generate a hash code thats
     * going to be used for the entire player Object
     * */
    @Override
    public int hashCode() {
        return Objects.hash(this.playerID);
    }

    /**
     * extend equal function
     * which compares the player ID since they're supposed to be unique
     * returns true if player ID's match and returns false if they don't*/
    @Override
    public boolean equals(Object anotherObject) {
        if (this == anotherObject) {
            return true;
        }
        if (anotherObject == null || getClass() != anotherObject.getClass()) {
            return false;
        }

        Player otherObject = (Player) anotherObject;
        if (this.playerID.equals(otherObject.playerID)) {
            return true;
        }
        return false;
    }
}
