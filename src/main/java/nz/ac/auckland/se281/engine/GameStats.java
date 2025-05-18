package nz.ac.auckland.se281.engine;

import java.util.ArrayList;
import java.util.List;
import nz.ac.auckland.se281.model.Colour;

public class GameStats {
  private int currentRound = 1;
  private List<Colour> humanChosenClrs = new ArrayList<>();
  private int[] countHumanChosenClrs = {0, 0, 0, 0};
  int redIndex = 0;
  int greenIndex = 1;
  int blueIndex = 2;
  int yellowIndex = 3;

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
        this.countHumanChosenClrs[this.blueIndex]++;
        break;
      case GREEN:
        this.countHumanChosenClrs[this.greenIndex]++;
        break;
      case RED:
        this.countHumanChosenClrs[this.redIndex]++;
        break;
      case YELLOW:
        this.countHumanChosenClrs[this.yellowIndex]++;
        break;
      default:
        break;
    }
  }

  // Returns the least used colour chosen by the human prioritising 1st in canonical order
  public int[] getCountHumanClrs() {
    return this.countHumanChosenClrs;
  }
  
}