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
import ca.ucalgary.hata.cpsc233w24demo3.objects.Game;

import java.util.Comparator;

public class GameComparator implements Comparator<Game> {

    @Override
    public int compare(Game game1, Game game2) {
        return game1.getGameName().compareTo(game2.getGameName());
    }
}