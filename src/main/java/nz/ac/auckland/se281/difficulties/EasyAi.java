package nz.ac.auckland.se281.difficulties;

import nz.ac.auckland.se281.engine.GameStats;
import nz.ac.auckland.se281.model.Colour;
import nz.ac.auckland.se281.strategies.ColourGetter;
import nz.ac.auckland.se281.strategies.RandomStrategy;
import nz.ac.auckland.se281.strategies.Strategy;

public class EasyAi implements Ai {
  private Strategy randomStrategy = new RandomStrategy();
  private ColourGetter colourGetter = new ColourGetter(randomStrategy);

  @Override
  public void updateStats(GameStats stats) {}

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
}
