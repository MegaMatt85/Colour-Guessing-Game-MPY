package nz.ac.auckland.se281.strategies;

import nz.ac.auckland.se281.engine.GameStats;
import nz.ac.auckland.se281.model.Colour;

public class LeastUsedStrategy implements Strategy{
  private GameStats stats;
  private Colour[] colourOrder = {Colour.YELLOW, Colour.BLUE, Colour.GREEN, Colour.RED};

  public LeastUsedStrategy(GameStats stats) {
    this.stats = stats;
  }

  // Returns the least used colour chosen by the human prioritising canonical order
  @Override
  public Colour getColour() {
    // Array of the counts for each colour in the same order as colourOrder
    int[] countHumanChosenClrs = stats.getCountHumanClrs();
    
    int leastUsedIndex = 0;
    int i = 0;

    // Cycles through the count of each colour the human has chosen
    for (int count : countHumanChosenClrs) {
      // changes the human's least used colour index if less used or higher priority
      if (count <= countHumanChosenClrs[leastUsedIndex]) {
        leastUsedIndex = i;
      }

      i++;
    }

    // Returns the colour corresponding to the index of the least used colour
    return this.colourOrder[leastUsedIndex];
  } 
}
