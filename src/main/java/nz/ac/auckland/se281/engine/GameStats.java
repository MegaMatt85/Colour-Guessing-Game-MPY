package nz.ac.auckland.se281.engine;

// import java.util.ArrayList;
// import java.util.List;
import nz.ac.auckland.se281.model.Colour;

public class GameStats {
  private int currentRound = 1;
  //private List<Colour> humanChosenClrs = new ArrayList<>();
  private Colour humanLastUsedClr;
  private Boolean aiLastRoundWon = false;
  private int countRed = 0;
  private int countGreen = 0;
  private int countBlue = 0;
  private int countYellow = 0;

  public int getRoundNo() {
    return this.currentRound;
  }

  // public List<Colour> getHumanChosenClrs() {
  //   return this.humanChosenClrs;
  // }

  public Colour getHumanLastUsedClr() {
    return this.humanLastUsedClr;
  }

  public Boolean getAiLastRoundWon() {
    return this.aiLastRoundWon;
  }

  public void incrementCurrentRound() {
    this.currentRound++;
  }

  public void setAiWinStatus(int aiPoints) {
    if (aiPoints > 0) {
      this.aiLastRoundWon = true;
    } else {
      this.aiLastRoundWon = false;
    }
  }

  public void addHumanChosenClr(Colour chosenColour) {
    //this.humanChosenClrs.add(chosenColour);
    this.humanLastUsedClr = chosenColour;
    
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