package ca.ucalgary.hata.cpsc233w24demo3.comparators;
/**
 * Demo 2 of the E-SPORTS TRACKER
 * Tutorial 14(All three of us)
 * John Vu 30204314
 * Hamza Ata 30227411
 * Martin Van 10130563
 * 03/20/2024
 *
 */
import ca.ucalgary.hata.cpsc233w24demo3.objects.GameAndPlayer;

import java.util.Comparator;

public class GameAndPlayerComparator implements Comparator<GameAndPlayer> {

    @Override
    public int compare(GameAndPlayer game1, GameAndPlayer game2) {
        String gameName1 = String.valueOf(game1.getGame());
        String gameName2 = String.valueOf(game2.getGame());

        return gameName1.compareTo(gameName2);
    }
}