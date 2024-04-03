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
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class GamePlayerCountComparator implements Comparator<String> {

    private HashMap<String, Integer> counter;

    public GamePlayerCountComparator(HashMap<String, Integer> counter) {
        this.counter = counter;
    }

    @Override
    public int compare(String game1, String game2) {
       return Integer.compare(counter.getOrDefault(game2, 0), counter.getOrDefault(game1, 0));
    }
}
