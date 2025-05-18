package nz.ac.auckland.se281.strategies;

import java.util.List;
import nz.ac.auckland.se281.engine.GameStats;
import nz.ac.auckland.se281.model.Colour;

public class LeastUsedStrategy implements Strategy{
  private GameStats stats;

  public LeastUsedStrategy(GameStats stats) {
    this.stats = stats;
  }

  @Override
  public Colour getColour() {
    return stats.getHumanLeastUsedClr();
  }
  
}
