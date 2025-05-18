package nz.ac.auckland.se281.engine;

import java.util.ArrayList;
import java.util.List;
import nz.ac.auckland.se281.model.Colour;

public class GameStats {
  private int currentRound = 1;
  private List<Colour> humanChosenClrs = new ArrayList<>();
  //private int[] countHumanChosenClrs = {0, 0, 0, 0};
  int countRed = 3;
  int countGreen = 2;
  int countBlue = 1;
  int countYellow = 0;

  public int getRoundNo() {
    return this.currentRound;
  }

  public List<Colour> getHumanChosenClrs() {
    return this.humanChosenClrs;
  }

  public void incrementCurrentRound() {
    this.currentRound++;
  }

  public void addHumanChosenClr(Colour chosenColour) {
    this.humanChosenClrs.add(chosenColour);
    
    // Increments the count of the colour chosen
    switch(chosenColour) {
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

  public int[] getCountHumanClrs() {
    return new int[] {this.countYellow, this.countBlue, this.countGreen, this.countRed};
  }
  
}