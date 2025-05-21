package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.difficulties.AI;
import nz.ac.auckland.se281.difficulties.AIFactory;
import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.model.Colour;

public class Game {
  public static String AI_NAME = "HAL-9000";
  private int numRounds;
  private boolean gameStarted = false;
  private GameStats stats;
  private Human human;
  private Difficulty difficulty;
  private AI ai;

  public Game() {}

  public void newGame(Difficulty difficulty, int numRounds, String[] options) {
    this.human = new Human(options[0]);
    this.numRounds = numRounds;
    this.difficulty = difficulty;
    this.stats = new GameStats();
    this.ai = AIFactory.createAI(this.difficulty);
    this.gameStarted = true;

    // Displays a welcome message to the human
    MessageCli.WELCOME_PLAYER.printMessage(this.human.getName());
  }

  public void play() {
    // Display error message if game not started
    if (!this.gameStarted) {
      MessageCli.GAME_NOT_STARTED.printMessage();
      return;
    }

    this.ai.updateStats(this.stats);
    
    // Display message for starting the current round
    MessageCli.START_ROUND.printMessage(this.stats.getRoundNo(), this.numRounds);

    // Recieves the AI's chosen and guessed colours
    Colour clrChosenAI = this.ai.chooseColour();
    Colour clrGuessedAI = this.ai.guessColour();

    // Recieves the human's chosen and guessed colours
    this.human.askColours();
    Colour clrChosenHuman = this.human.getChosenColour();
    Colour clrGuessedHuman = this.human.getGuessedColour();

    // Displays the human's and AI's move info
    MessageCli.PRINT_INFO_MOVE.printMessage(Game.AI_NAME, clrChosenAI, clrGuessedAI);
    MessageCli.PRINT_INFO_MOVE.printMessage(
        this.human.getName(), clrChosenHuman, clrGuessedHuman);

    Colour powerColour = getPowerColour();

    int humanPoints = 0;
    int aiPoints = 0;

    // Allocates points earned this round to the AI and the human
    if (clrGuessedHuman.equals(clrChosenAI)) {
      // Gives the human a point if they guess the AI's chosen colour
      humanPoints++;
      if (clrGuessedHuman.equals(powerColour)) {
        // Gives the human 2 more points if they guess the power colour
        humanPoints += 2;
      }
    }
    if (clrGuessedAI.equals(clrChosenHuman)) {
      // Gives the AI a point if they guess the human's chosen colour
      aiPoints++;
      if (clrGuessedAI.equals(powerColour)) {
        // Gives the AI 2 more points if they guess the power colour
        aiPoints += 2;
      }
    }

    // Displays the human's and AI's points earned after the round
    MessageCli.PRINT_OUTCOME_ROUND.printMessage(
        this.human.getName(), humanPoints);
    MessageCli.PRINT_OUTCOME_ROUND.printMessage(Game.AI_NAME, aiPoints);

    // Update current game statistics
    this.stats.addHumanChosenClr(clrChosenHuman);
    this.stats.addAiPoints(aiPoints);
    this.stats.addHumanPoints(humanPoints);
    this.stats.incrementCurrentRound();

    // Displays the game over messages if the round number has been reached
    if (this.stats.getRoundNo() > this.numRounds) {
      this.announceWinner();
    }
  }

  public void showStats() {
    // Display error message if game not started
    if (!this.gameStarted) {
      MessageCli.GAME_NOT_STARTED.printMessage();
      return;
    }

    // Print the total points earned by each player this game
    MessageCli.PRINT_PLAYER_POINTS.printMessage(
        this.human.getName(), this.stats.getHumanPoints());
    MessageCli.PRINT_PLAYER_POINTS.printMessage(
        Game.AI_NAME, this.stats.getAiPoints());
  }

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

  // Displays the game over messages
  private void announceWinner() {
    // Prints the total points earned by each player and the game over message
    MessageCli.PRINT_PLAYER_POINTS.printMessage(
        this.human.getName(), this.stats.getHumanPoints());
    MessageCli.PRINT_PLAYER_POINTS.printMessage(
        Game.AI_NAME, this.stats.getAiPoints());
    MessageCli.PRINT_END_GAME.printMessage();

    if (this.stats.getHumanPoints() > this.stats.getAiPoints()) {
      // Prints for the human winning if they have more points than the AI
      MessageCli.PRINT_WINNER_GAME.printMessage(this.human.getName());
      
    } else if (this.stats.getHumanPoints() < this.stats.getAiPoints()) {
      // Prints for the AI winning if they have more points than the human
      MessageCli.PRINT_WINNER_GAME.printMessage(Game.AI_NAME);

    } else {
      // Prints for a tie if both players have the same number of points
      MessageCli.PRINT_TIE_GAME.printMessage();
    }
   
    this.gameStarted = false;
  }
}

