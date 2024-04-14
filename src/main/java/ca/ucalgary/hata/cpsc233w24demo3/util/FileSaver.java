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
import ca.ucalgary.hata.cpsc233w24demo3.objects.GameAndPlayer;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FileSaver {

    /**
     * Save the data to the file
     * uses a file writer to write to the file
     * writes the games and players to the file
     * adds the game name, platform, platform type, version, player name, player record, player ID, and player rank
     * writes file in a certain format
     * @param file
     * @param data
     * @return
     */
    public static boolean save(File file, Data data) {

        try (FileWriter fileWriter = new FileWriter(file)) {
            //write the games and players to the file
            fileWriter.write("Games and Players:\n");
            //loop through the game and player list
            for (GameAndPlayer gamePlayer : data.getGameAndPlayerList()) {
                //add the game name, platform, platform type, version, player name, player record, player ID, and player rank in the order
                fileWriter.write(String.format("%s,%s,%s,%s,%s,%s,%s,%s%n", gamePlayer.getGame().getGameName(), gamePlayer.getGame().getGamePlatform(),
                        gamePlayer.getGame().getGamePlatformType(), gamePlayer.getGame().getGameVersion(),
                        //player name, player record, player ID, and player rank
                        gamePlayer.getPlayer().getPlayerName(), gamePlayer.getPlayer().isPlayerRecord(), gamePlayer.getPlayer().getPlayerID(), gamePlayer.getPlayer().getPlayerRank()));

            }
            //flush the file writer
            fileWriter.flush();

            //catch an IO exception
        } catch (IOException e) {
            return false;
        }
        return true;
    }
}
