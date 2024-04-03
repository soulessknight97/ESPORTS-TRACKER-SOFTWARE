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
import ca.ucalgary.hata.cpsc233w24demo3.objects.Player;

import java.util.Comparator;

public class PlayerComparator implements Comparator<Player> {

    @Override
    public int compare(Player player1, Player player2) {
        return player1.getPlayerName().compareTo(player2.getPlayerName());
    }
}