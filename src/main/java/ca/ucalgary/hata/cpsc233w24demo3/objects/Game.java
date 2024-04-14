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

public class Game implements Comparable<Game> {
    //attributes
    private String gameName;
    private String gamePlatform;
    private int gamePlatformType;
    private double gameVersion;

    //constructor

    public Game(String gameName, String gamePlatform, int gamePlatformType, double gameVersion) {
        this.gameName = gameName;
        this.gamePlatform = gamePlatform;
        this.gamePlatformType = gamePlatformType;
        this.gameVersion = gameVersion;
    }

    //getters and setters
    public String getGameName() {
        return gameName;
    }

    public void setGameName(String gameName) {
        this.gameName = gameName;
    }

    public String getGamePlatform() {
        return gamePlatform;
    }

    public void setGamePlatform(String gamePlatform) {
        this.gamePlatform = gamePlatform;
    }

    public int getGamePlatformType() {
        return gamePlatformType;
    }


    public void setGamePlatformType(int gamePlatformType) {
        this.gamePlatformType = gamePlatformType;
    }

    public double getGameVersion() {
        return gameVersion;
    }

    public void setGameVersion(double gameVersion) {
        this.gameVersion = gameVersion;
    }


    //string representation of the object
    //For testing
    @Override
    public String toString() {
        return "Game{" +
                "name='" + gameName + '\'' +
                ", platform='" + gamePlatform + '\'' +
                ", platformType=" + gamePlatformType +
                ", version=" + gameVersion +
                '}';
    }


    /**
     * extends hash code function
     * uses multiple fields of Game object
     * */
    @Override
    public int hashCode() {
        return Objects.hash(this.gameName, this.gamePlatform, this.gamePlatformType, this.gameVersion);
    }

    /**
     * extend equal function
     * which compares all the attributes of the game function and if they are equal
     * it deems if one Game object is equal to another
     * */
    @Override
    public boolean equals(Object anotherObject) {
        if (this == anotherObject) {
            return true;
        }
        if (anotherObject == null || getClass() != anotherObject.getClass()) {
            return false;
        }

        Game otherObject = (Game) anotherObject;
        if (this.getGameName().equals(otherObject.getGameName())
                && this.getGamePlatform().equals(otherObject.getGamePlatform())
                && this.getGamePlatformType() == otherObject.getGamePlatformType()
                && this.getGameVersion() == otherObject.getGameVersion()) {
            return true;
        }
        return false;
    }


    @Override
    public int compareTo(Game o) {
        return Double.compare(this.gameVersion, o.gameVersion);
    }
}