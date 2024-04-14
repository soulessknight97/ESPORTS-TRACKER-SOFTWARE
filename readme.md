## CPSC 233 Final Project (ESPORTS Tracker)
## Authors:
* John Vu 30204314
* Hamza Ata 30227411
* Martin Van 10130563

## About:
This application is an e-sports tracker for video games and its players. It records 
information such as game name, game platform, game platform type, game version,
player name, player record, player ID and player rank and stores that information in table.
It also performs multiple special functions. It can load text from a .csv file 
and save to it too. 

## How to run:

There are multiple ways to run it:

* MainGUI
* Main
* Shell

## Main GUI:

You can run the program via the MainGUI.java file if you're using an IDE and it 
will launch the application for you. 

## Main:

Alternatively, if you don't want to run the GUI and just want to run the program without 
GUI, you can run the Main.java file in IDE and it will launch the program in console.

## Shell:

Another way, it is also possible to run it with something like the following if you only use the base
JavaFX components. 

* java --module-path "C:\Program Files\Java\javafx-sdk-21.0.1\lib" --add-modules
javafx.controls,javafx.fxml -jar GroupProject.jar

Your --module-path will be different than the above example provided. You can download the latest JavaFX sdk from
* https://gluonhq.com/products/javafx/ 

for Windows (my OS) and install it. Then you can use the
location of installation "C:\Program Files\Java\javafx-sdk-21.0.1\lib" to run your program


