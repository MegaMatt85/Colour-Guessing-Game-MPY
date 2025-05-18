package nz.ac.auckland.se281.difficulties;

import nz.ac.auckland.se281.engine.GameStats;
import nz.ac.auckland.se281.model.Colour;
import nz.ac.auckland.se281.strategies.ColourGetter;
import nz.ac.auckland.se281.strategies.Strategy;
import nz.ac.auckland.se281.strategies.RandomStrategy;

public class Easy implements AI {
  private Strategy randomStrategy = new RandomStrategy();
  private ColourGetter colourGetter = new ColourGetter(this.randomStrategy);

  @Override
  public Colour chooseColour() {
    // Only uses the Random strategy
    return this.colourGetter.getColour();
  }

  @Override
  public Colour guessColour() {
    // Only uses the Random strategy
    return this.colourGetter.getColour();
  }

  @Override
  public void updateStats(GameStats stats) {
    return;
  }
  
}
