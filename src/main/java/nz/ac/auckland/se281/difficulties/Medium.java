package nz.ac.auckland.se281.difficulties;

import nz.ac.auckland.se281.engine.GameStats;
import nz.ac.auckland.se281.model.Colour;
import nz.ac.auckland.se281.strategies.AvoidLastStrategy;
import nz.ac.auckland.se281.strategies.ColourGetter;
import nz.ac.auckland.se281.strategies.RandomStrategy;
import nz.ac.auckland.se281.strategies.Strategy;

public class Medium implements AI {
  private GameStats stats;
  private Strategy randomStrategy = new RandomStrategy();
  private Strategy avoidLastStrategy;
  private ColourGetter colourGetter = new ColourGetter(randomStrategy);

  @Override
  public Colour chooseColour() {
    // Only uses the Random strategy
    this.colourGetter.setStrategy(randomStrategy);
    return this.colourGetter.getColour();
  }

  @Override
  public Colour guessColour() {
    // Uses the Random strategy if on the first round
    if (this.stats.getRoundNo() == 1) {
      this.colourGetter.setStrategy(randomStrategy);
      return this.colourGetter.getColour();
    }

    // Uses the AvoidLast strategy otherwise
    this.colourGetter.setStrategy(avoidLastStrategy);
    return this.colourGetter.getColour();
  }

  @Override
  public void updateStats(GameStats stats) {
    // Updates the strategies with the latest game statistics
    this.stats = stats;
    this.avoidLastStrategy = new AvoidLastStrategy(stats);
  }
  
}
