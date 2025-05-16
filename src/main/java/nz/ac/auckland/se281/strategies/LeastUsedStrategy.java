package nz.ac.auckland.se281.strategies;

import nz.ac.auckland.se281.engine.GameStats;
import nz.ac.auckland.se281.model.Colour;

public class LeastUsedStrategy implements Strategy{
  private GameStats stats;

  public LeastUsedStrategy(GameStats stats) {
    this.stats = stats;
  }

  @Override
  public Colour getColour() {
    // Returns a random colour
    Colour colour = Colour.getRandomColourForAi();
    return colour;
  }
  
}
