package nz.ac.auckland.se281.strategies;

import nz.ac.auckland.se281.engine.GameStats;
import nz.ac.auckland.se281.model.Colour;

public class AvoidLastStrategy implements Strategy {
  private GameStats stats;

  public AvoidLastStrategy(GameStats stats) {
    this.stats = stats;
  }

  @Override
  public Colour getColour() {
    // Returns a random colour
    Colour colourChosen = Colour.getRandomColourForAi();
    return colourChosen;
  }
  
}
