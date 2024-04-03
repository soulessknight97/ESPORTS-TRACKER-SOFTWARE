package ca.ucalgary.hata.cpsc233w24demo3.util;
/**
 * Demo 2 of the E-SPORTS TRACKER
 * Tutorial 14(All three of us)
 * John Vu 30204314
 * Hamza Ata 30227411
 * Martin Van 10130563
 * 03/20/2024
 *
 */
import Core.Data;
import ca.ucalgary.hata.cpsc233w24demo3.objects.Game;
import ca.ucalgary.hata.cpsc233w24demo3.objects.GameAndPlayer;
import ca.ucalgary.hata.cpsc233w24demo3.objects.Player;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileLoader {

    public static Data load(File file) {


        Data data = new Data();
        try (Scanner scanner = new Scanner(file)) {
            String line = scanner.nextLine();
            if (!line.equals("Games and Players: ")) {
                System.err.println("could not find Games and Players header!");
                return null;
            }
            while (scanner.hasNextLine()) {
                line = scanner.nextLine();
                System.out.println("Line: " + line);

                String[] splitPart = line.split(",");
                if (splitPart.length != 8){
                    System.err.println("Games and player entry was not the right length");
                    return null;
                }
                String gameName = splitPart[0];
                String gamePlatform = splitPart[1];
                int gamePlatformType = Integer.parseInt(splitPart[2]);
                double gameVersion = Double.parseDouble(splitPart[3]);
                String playerName = splitPart[4];
                boolean playerRecord = Boolean.parseBoolean(splitPart[5]);
                String playerID = splitPart[6];
                int playerRank = Integer.parseInt(splitPart[7]);
                data.StoreNewGame(gameName, gamePlatform, gamePlatformType,gameVersion,playerName,playerRecord,playerID,playerRank);


            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Exception occurred while reading the file");
            return null;
        }
        return data;


    }

//            while (scanner.hasNextLine()) {
//                line = scanner.nextLine();
//                if (line.equals("Games only: ")){
//                    String[] splitPart = line.split(",");
//                    String gameName = splitPart[0];
//                    String gamePlatform = splitPart[1];
//                    int gamePlatformType = Integer.parseInt(splitPart[2]);
//                    double gameVersion = Double.parseDouble(splitPart[3]);
//                    String playerName = splitPart[4];
//                    boolean playerRecord = Boolean.parseBoolean(splitPart[5]);
//                    String playerID = splitPart[6];
//                    int playerRank = Integer.parseInt(splitPart[7]);
//                    data.StoreNewGame(gameName, gamePlatform, gamePlatformType,gameVersion,playerName,playerRecord,playerID,playerRank);
//                } else if (line.equals("Players only: ")) {
//                    String[] splitPart = line.split(",");
//                    String gameName = splitPart[0];
//                    String gamePlatform = splitPart[1];
//                    int gamePlatformType = Integer.parseInt(splitPart[2]);
//                    double gameVersion = Double.parseDouble(splitPart[3]);
//                    String playerName = splitPart[4];
//                    boolean playerRecord = Boolean.parseBoolean(splitPart[5]);
//                    String playerID = splitPart[6];
//                    int playerRank = Integer.parseInt(splitPart[7]);
//                    data.StoreNewGame(gameName, gamePlatform, gamePlatformType,gameVersion,playerName,playerRecord,playerID,playerRank);
//
//                }
//
//
//
//            }




}
