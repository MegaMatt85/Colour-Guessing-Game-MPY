package nz.ac.auckland.se281.strategies;

import nz.ac.auckland.se281.engine.GameStats;
import nz.ac.auckland.se281.model.Colour;

public class LeastUsedStrategy implements Strategy{
  private GameStats stats;
  /*RED, GREEN, BLUE, YELLOW (red highest priority*/
  private Colour[] colourList = {Colour.RED, Colour.GREEN, Colour.BLUE, Colour.YELLOW};

  public LeastUsedStrategy(GameStats stats) {
    this.stats = stats;
  }

  @Override
  public Colour getColour() {
    int[] countHumanChosenClrs = stats.getCountHumanClrs();

    int leastUsedIndex = 0;
    int i = 0;

    // Cycles through the count of each colour the human has chosen
    for (int count : countHumanChosenClrs) {
      // Updates the index for the human's least used colour
      if (count < countHumanChosenClrs[leastUsedIndex]) {
        leastUsedIndex = i;
      }
      i++;
    }

    // Returns the colour corresponding to the index of the least used colour
    return this.colourList[leastUsedIndex];
  }
  
}
