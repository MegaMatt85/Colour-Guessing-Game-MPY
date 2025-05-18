package nz.ac.auckland.se281.difficulties;

import nz.ac.auckland.se281.engine.GameStats;
import nz.ac.auckland.se281.model.Colour;
import nz.ac.auckland.se281.strategies.AvoidLastStrategy;
import nz.ac.auckland.se281.strategies.ColourGetter;
import nz.ac.auckland.se281.strategies.LeastUsedStrategy;
import nz.ac.auckland.se281.strategies.RandomStrategy;
import nz.ac.auckland.se281.strategies.Strategy;

public class Hard implements AI {
  private Strategy randomStrategy = new RandomStrategy();
  private Strategy avoidLastStrategy;
  private Strategy leastUsedStrategy;
  private ColourGetter colourGetter = new ColourGetter(this.randomStrategy);
  private GameStats stats;

  public Hard(GameStats stats) {
    this.stats = stats;
    this.avoidLastStrategy = new AvoidLastStrategy(stats);
    this.leastUsedStrategy = new LeastUsedStrategy(stats);
  }

  @Override
  public Colour chooseColour() {
    // Only uses the Random strategy
    return this.colourGetter.getColour();
  }

  @Override
  public Colour guessColour() {
    // Use Random strategy if on round 1 or 2
    if (this.stats.getRoundNo() < 3) {
      return this.colourGetter.getColour();
    }

    // Use the LeastUsed strategy on round 3
    this.colourGetter.setStrategy(this.leastUsedStrategy);
    return this.colourGetter.getColour();
  }
  
}
