package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.cli.Utils;
import nz.ac.auckland.se281.difficulties.AI;
import nz.ac.auckland.se281.difficulties.AIFactory;
import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.model.Colour;

public class Game {
  public static String AI_NAME = "HAL-9000";
  private int numRounds;
  private GameStats stats = new GameStats();
  private Human human;
  private Difficulty difficulty;

  public Game() {}

  public void newGame(Difficulty difficulty, int numRounds, String[] options) {
    this.human = new Human(options[0]);
    this.numRounds = numRounds;
    this.difficulty = difficulty;

    // Displays a welcome message to the human
    MessageCli.WELCOME_PLAYER.printMessage(this.human.getName());
  }

  public void play() {
    // Display message for starting the current round
    MessageCli.START_ROUND.printMessage(this.stats.getRoundNo(), this.numRounds);

    // Prints message asking human to input colours
    MessageCli.ASK_HUMAN_INPUT.printMessage();

    // Creates the AI (Easy, medium, or hard) and recieves its chosen and guessed colours
    AI ai = AIFactory.createAI(this.difficulty, this.stats);
    Colour clrChosenAI = ai.chooseColour();
    Colour clrGuessedAI = ai.guessColour();

    // Recieves the human's chosen and guessed colours
    this.human.askColours();
    Colour clrChosenHuman = this.human.getChosenColour();
    Colour clrGuessedHuman = this.human.getGuessedColour();

    // Displays the human's and AI's move info
    MessageCli.PRINT_INFO_MOVE.printMessage(Game.AI_NAME, clrChosenAI, clrGuessedAI);
    MessageCli.PRINT_INFO_MOVE.printMessage(this.human.getName(), clrChosenHuman, clrGuessedHuman);

    Colour powerColour = getPowerColour();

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
    MessageCli.PRINT_OUTCOME_ROUND.printMessage(this.human.getName(), humanPoints);
    MessageCli.PRINT_OUTCOME_ROUND.printMessage(Game.AI_NAME, AIPoints);

    this.stats.addHumanChosenClr(clrChosenHuman);
    this.stats.incrementCurrentRound();
  }

  public void showStats() {}

  // Returns the power colour if the round number is a multiple of 3
  private Colour getPowerColour() {
    Colour powerColour = null;

    // Displays and returns the power colour
    if (this.stats.getRoundNo() % 3 == 0) {
      powerColour = Colour.getRandomColourForPowerColour();
      MessageCli.PRINT_POWER_COLOUR.printMessage(powerColour);
    }
    
    return powerColour;
  }

}

