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
    Colour lastChosenColour = this.stats.getHumanLastUsedClr();

    // Returns a random colour exluding the human's last used one
    Colour colour = Colour.getRandomColourExcluding(lastChosenColour);
    return colour;
  }
  
}
