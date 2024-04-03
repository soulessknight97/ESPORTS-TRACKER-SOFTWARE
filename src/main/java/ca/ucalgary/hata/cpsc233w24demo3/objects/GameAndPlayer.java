package ca.ucalgary.hata.cpsc233w24demo3.objects;
/**
 * Demo 2 of the E-SPORTS TRACKER
 * Tutorial 14(All three of us)
 * John Vu 30204314
 * Hamza Ata 30227411
 * Martin Van 10130563
 * 03/20/2024
 *
 */
public class GameAndPlayer {

    private Game game;
    private Player player;

    public GameAndPlayer(Game game, Player player) {
        this.game = game;
        this.player = player;
    }

    public Game getGame() {
        return game;
    }

    public void setGame(Game game) {
        this.game = game;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    @Override
    public String toString() {
        return "Game{" +
                "name='" + game.getGameName() + '\'' +
                ", platform='" + game.getGamePlatform() + '\'' +
                ", platformType=" + game.getGamePlatformType() + '\'' +
                ", version=" + game.getGameVersion() + '\'' +
                "playerName='" + player.getPlayerName() + '\'' +
                ", playerID='" + player.isPlayerRecord() + '\'' +
                ", playerRecord=" + player.getPlayerID() +
                ", playerRank=" + player.getPlayerRank() +
                '}';
    }
}
