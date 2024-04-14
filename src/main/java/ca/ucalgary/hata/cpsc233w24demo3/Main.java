package ca.ucalgary.hata.cpsc233w24demo3;

import java.io.File;

/**
 * Demo 2 of the E-SPORTS TRACKER
 * Tutorial 14(All three of us)
 * John Vu 30204314
 * Hamza Ata 30227411
 * Martin Van 10130563
 * 03/20/2024
 */
//test commit
public class Main {

    public static void main(String[] args) {

        // if the args is greater than 2 print an error message
        if (args.length > 2) {
            System.err.println("Expected one command line argument for filename to load from");
        }
        if (args.length == 1) {
            //if args is equal to 1
            String fileName = args[0];
            File file = new File(args[0]);
            if (!file.exists() || !file.canRead()) {
                System.err.println("Cannot load from the file " + fileName);
                System.exit(1);
            }
            Menu.menuLoop(file);
        } else {
            Menu.menuLoop(null);
        }


    }


}