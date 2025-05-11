package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.cli.MessageCli;

public class Game {
  public static String AI_NAME = "HAL-9000";
  private int numRounds;
  private int currentRound = 1;

  public Game() {}

  public void newGame(Difficulty difficulty, int numRounds, String[] options) {
    // Prints the welcome player message with the inputted name
    String namePlayer = options[0];
    MessageCli.WELCOME_PLAYER.printMessage(namePlayer);

    this.numRounds = numRounds;
  }

  public void play() {
    // Display message for starting the current round
    MessageCli.START_ROUND.printMessage(this.currentRound, this.numRounds);

    this.currentRound++;
  }

  public void showStats() {}
}
