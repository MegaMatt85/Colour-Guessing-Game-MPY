package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.model.Colour;

public class GameStats {
  private Colour humanLastUsedClr;
  private Boolean aiLastRoundWon = false;
  private int currentRound = 1;
  private int aiPoints = 0;
  private int humanPoints = 0;
  private int countRed = 0;
  private int countGreen = 0;
  private int countBlue = 0;
  private int countYellow = 0;

  public int[] getCountHumanClrs() {
    return new int[] {this.countYellow, this.countBlue, this.countGreen, this.countRed};
  }

  public int getRoundNo() {
    return this.currentRound;
  }

  public Colour getHumanLastUsedClr() {
    return this.humanLastUsedClr;
  }

  public Boolean getAiWinStatus() {
    return this.aiLastRoundWon;
  }

  public int getHumanPoints() {
    return this.humanPoints;
  }

  public int getAiPoints() {
    return this.aiPoints;
  }

  public void incrementCurrentRound() {
    this.currentRound++;
  }

  public void addAiPoints(int aiPoints) {
    this.aiPoints += aiPoints;

    // Updates the AI's win status depending on if it earned points last round
    if (aiPoints > 0) {
      this.aiLastRoundWon = true;
    } else {
      this.aiLastRoundWon = false;
    }
  }

  public void addHumanPoints(int humanPoints) {
    this.humanPoints += humanPoints;
  }

  public void addHumanChosenClr(Colour chosenColour) {
    this.humanLastUsedClr = chosenColour;
    
    // Increments the count of the colour chosen
    switch (chosenColour) {
      case BLUE:
        this.countBlue++;
        break;
      case GREEN:
        this.countGreen++;
        break;
      case RED:
        this.countRed++;
        break;
      case YELLOW:
        this.countYellow++;
        break;
      default:
        break;
    }
  }
}