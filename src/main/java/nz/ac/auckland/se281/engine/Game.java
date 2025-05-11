package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.cli.Utils;
import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.model.Colour;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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

    // Prints message asking human to input colours
    MessageCli.ASK_HUMAN_INPUT.printMessage();

    // Prints error message for invalid colour inputs until valid inputs entered
    while (!areColoursValid()) {
      MessageCli.INVALID_HUMAN_INPUT.printMessage();
    }

    // Prints the power colour if the round number is a multiple of 3
    if (this.currentRound % 3 == 0) {
      String powerColour = Colour.getRandomColourForPowerColour().toString();
      MessageCli.PRINT_POWER_COLOUR.printMessage(powerColour);
    }

    this.currentRound++;
  }

  public void showStats() {}

  // Checks if the user has inputted 2 valid colours
  public boolean areColoursValid() {
    // Recieves inputted colours from the human
    String input = Utils.scanner.nextLine();

    // Check that 2 arguments have been entered
    String[] arguments = input.split(" ");
    if (arguments.length != 2) {
      return false;
    }

    // Checks if inputs are valid colours
    List<String> validColours = Arrays.asList("RED", "GREEN", "BLUE", "YELLOW", "R", "G", "B", "Y");
    if ((arguments.length == 2) 
      && (validColours.contains(arguments[0]))
      && (validColours.contains(arguments[1]))) {
      return true;
    }

    return false;
  } 
}
