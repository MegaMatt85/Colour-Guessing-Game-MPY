package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.cli.Utils;
import nz.ac.auckland.se281.difficulties.AI;
import nz.ac.auckland.se281.difficulties.AIFactory;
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
  private String namePlayer;
  private Difficulty difficulty;

  public Game() {}

  public void newGame(Difficulty difficulty, int numRounds, String[] options) {
    // Prints the welcome player message with the inputted name
    this.namePlayer = options[0];
    MessageCli.WELCOME_PLAYER.printMessage(this.namePlayer);

    this.numRounds = numRounds;

    this.difficulty = difficulty;
  }

  public void play() {
    // Display message for starting the current round
    MessageCli.START_ROUND.printMessage(this.currentRound, this.numRounds);

    // Prints message asking human to input colours
    MessageCli.ASK_HUMAN_INPUT.printMessage();

    // Creates the AI (either Easy, medium, or hard)
    AI AI = AIFactory.createAI(this.difficulty);

    // AI's chosen and guessed colours
    Colour clrChosenAI = AI.chooseColour();
    Colour clrGuessedAI = AI.guessColour();

    // Human's chosen and guessed colours
    Colour clrChosenHuman;
    Colour clrGuessedHuman;

    Colour powerColour = null;

    // Prints error message for invalid colours until valid inputs entered
    while (true) {
      // Recieves inputted colours from the human and checks if they are valid
      String input = Utils.scanner.nextLine();
      String[] colours = input.split(" ");

      // Sets the human's chosen and guessed colours
      if (areColoursValid(colours)) {
        clrChosenHuman = Colour.fromInput(colours[0]);
        clrGuessedHuman = Colour.fromInput(colours[1]);
        break;
      }

      // Displays an error message if the human does not enter valid colours
      MessageCli.INVALID_HUMAN_INPUT.printMessage();
    }

    // Displays the human's and AI's move info
    MessageCli.PRINT_INFO_MOVE.printMessage(Game.AI_NAME, clrChosenAI, clrGuessedAI);
    MessageCli.PRINT_INFO_MOVE.printMessage(this.namePlayer, clrChosenHuman, clrGuessedHuman);

    // Prints the power colour if the round number is a multiple of 3
    if (this.currentRound % 3 == 0) {
      powerColour = Colour.getRandomColourForPowerColour();
      MessageCli.PRINT_POWER_COLOUR.printMessage(powerColour);
    }

    int humanPoints = 0;
    int AIPoints = 0;

    // Allocates points earned this round to the AI and the human
    if (clrGuessedHuman.equals(clrChosenAI)) {
      // Gives the human a point if they guess the AI's chosen colour
      humanPoints++;
      if (clrGuessedHuman.equals(powerColour)) {
        // Gives the human another 2 points if their guessed colour is the power colour
        humanPoints += 2;
      }
    }
    if (clrGuessedAI.equals(clrChosenHuman)) {
      // Gives an AI a point if they guess the human's chosen colour
      AIPoints++;
      if (clrGuessedAI.equals(powerColour)) {
        // Gives the AI another 2 points if their guessed colour is the power colour
        AIPoints += 2;
      }
    }

    // Displays the human's and AI's points earned after the round
    MessageCli.PRINT_OUTCOME_ROUND.printMessage(this.namePlayer, humanPoints);
    MessageCli.PRINT_OUTCOME_ROUND.printMessage(Game.AI_NAME, AIPoints);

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
    if ((colours.length == 2) 
      && (Colour.fromInput(colours[0]) != null)
      && (Colour.fromInput(colours[1]) != null)) {
      return true;
    }

    return false;
  }
}
