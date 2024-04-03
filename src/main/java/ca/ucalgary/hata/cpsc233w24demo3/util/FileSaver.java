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
import java.io.FileWriter;
import java.io.IOException;

public class FileSaver {

    public static boolean save(File file, Data data){
        try(FileWriter fileWriter = new FileWriter(file)){

            fileWriter.write("Games and Players: \n");
            for(GameAndPlayer gamePlayer: data.getGameAndPlayerList()){
                fileWriter.write(String.format("%s,%s,%s,%s,%s,%s,%s,%s%n", gamePlayer.getGame().getGameName(), gamePlayer.getGame().getGamePlatform(),
                        gamePlayer.getGame().getGamePlatformType(), gamePlayer.getGame().getGameVersion(),
                        gamePlayer.getPlayer().getPlayerName(), gamePlayer.getPlayer().isPlayerRecord(), gamePlayer.getPlayer().getPlayerID(), gamePlayer.getPlayer().getPlayerRank()));

            }
            fileWriter.flush();
//            fileWriter.write("Games only: \n");
//            for(Game game: data.getGameOnlyList()){
//                fileWriter.write(String.format("%s,%s,%s,%s%n", game.getGameName(), game.getGamePlatform(), game.getGamePlatformType(), game.getGameVersion()));
//            }
//            fileWriter.flush();
//            fileWriter.write("Players only: \n");
//            for(Player player: data.getPlayerOnlyList()){
//                fileWriter.write(String.format("%s,%s,%s,%s%n",player.getPlayerName(), player.isPlayerRecord(), player.getPlayerID(), player.getPlayerRank()));
//            }
//            fileWriter.flush();

        } catch (IOException e) {
            return false;
        }
        return true;
    }
}
