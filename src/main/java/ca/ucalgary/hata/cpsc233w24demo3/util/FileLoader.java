package ca.ucalgary.hata.cpsc233w24demo3.util;
/**
 * Demo 2 of the E-SPORTS TRACKER
 * Tutorial 14(All three of us)
 * John Vu 30204314
 * Hamza Ata 30227411
 * Martin Van 10130563
 * 03/20/2024
 */

import ca.ucalgary.hata.cpsc233w24demo3.Data;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class FileLoader {


    /**
     * Load the data from the file
     * uses a scanner to read the file
     * if the line is not equal to Games and Players then print an error message
     * reads line by line and splits the line by commas
     * then stores the new game
     */
    public static Data load(File file) {

        // Create a new Data object
        Data data = new Data();
        try (Scanner scanner = new Scanner(file)) {
            // Read the first line
            String line = scanner.nextLine();
            //if the line is not equal to Games and Players then print an error message
            if (!line.equals("Games and Players:")) {
                System.err.println("could not find Games and Players header!");
                return null;
            }
            //while the scanner has a next line
            while (scanner.hasNextLine()) {
                //read the next line
                line = scanner.nextLine();
                System.out.println("Line: " + line);
                //split the line by commas
                String[] splitPart = line.split(",");
                //if the split part is not equal to 8 then print an error message
                if (splitPart.length != 8) {
                    System.err.println("Games and player entry was not the right length");
                    return null;
                }
                //store the new game
                //split the parts
                String gameName = splitPart[0];
                //platform
                String gamePlatform = splitPart[1];
                //platform type
                int gamePlatformType = Integer.parseInt(splitPart[2]);
                //game version
                double gameVersion = Double.parseDouble(splitPart[3]);
                //player name
                String playerName = splitPart[4];
                //player record
                boolean playerRecord = Boolean.parseBoolean(splitPart[5]);
                //player ID
                String playerID = splitPart[6];
                //player rank
                int playerRank = Integer.parseInt(splitPart[7]);
                //store the new game
                data.StoreNewGame(gameName, gamePlatform, gamePlatformType, gameVersion, playerName, playerRecord, playerID, playerRank);


            }
            //if the scanner does not have a next line then print an error message
        } catch (IOException | NumberFormatException e) {
            System.err.println("Exception occurred while reading the file");
            return null;
        }
        return data;


    }


}
