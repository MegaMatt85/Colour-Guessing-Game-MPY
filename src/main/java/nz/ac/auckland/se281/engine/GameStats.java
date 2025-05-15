package nz.ac.auckland.se281.engine;

import java.util.ArrayList;
import java.util.List;
import nz.ac.auckland.se281.model.Colour;

public class GameStats {
  private int currentRound = 1;
  private List<Colour> humanChosenClrs = new ArrayList<>();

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
  }
  
}
