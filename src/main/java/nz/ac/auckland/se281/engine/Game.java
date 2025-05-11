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
    while (true) {
      // Recieves inputted colours from the human and checks if they are valid
      String input = Utils.scanner.nextLine();
      String[] colours = input.split(" ");
      if (areColoursValid(colours)) {
        break;
      }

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
  public boolean areColoursValid(String[] colours) {
    // Check that 2 arguments have been entered
    if (colours.length != 2) {
      return false;
    }

    // Checks if inputs are valid colours
    List<String> validColours = Arrays.asList("RED", "GREEN", "BLUE", "YELLOW", "R", "G", "B", "Y");
    if ((colours.length == 2) 
      && (validColours.contains(colours[0]))
      && (validColours.contains(colours[1]))) {
      return true;
    }

    return false;
  } 
}
