package nz.ac.auckland.se281.difficulties;

import nz.ac.auckland.se281.engine.GameStats;
import nz.ac.auckland.se281.model.Colour;
import nz.ac.auckland.se281.strategies.AvoidLastStrategy;
import nz.ac.auckland.se281.strategies.ColourGetter;
import nz.ac.auckland.se281.strategies.LeastUsedStrategy;
import nz.ac.auckland.se281.strategies.RandomStrategy;
import nz.ac.auckland.se281.strategies.Strategy;

public class HardAi implements Ai {
  private Strategy randomStrategy = new RandomStrategy();
  private Strategy avoidLastStrategy;
  private Strategy leastUsedStrategy;
  private Strategy lastUsedStrategy;
  private Strategy switchStrategy;
  private ColourGetter colourGetter = new ColourGetter(randomStrategy);
  private GameStats stats;

  @Override
  public void updateStats(GameStats stats) {
    // Updates the strategies with the latest game statistics
    this.stats = stats;
    this.avoidLastStrategy = new AvoidLastStrategy(stats);
    this.leastUsedStrategy = new LeastUsedStrategy(stats);
  }

  @Override
  public Colour chooseColour() {
    // Only uses the Random strategy
    this.colourGetter.setStrategy(randomStrategy);
    return this.colourGetter.getColour();
  }

  //
  @Override
  public Colour guessColour() {
    int roundNo = this.stats.getRoundNo();
    
    if (roundNo < 3) {
      // Use Random strategy if on round 1 or 2
      this.colourGetter.setStrategy(randomStrategy);
      return this.colourGetter.getColour();

    } else if (roundNo == 3) {
      // Use the LeastUsed strategy on round 3
      this.colourGetter.setStrategy(this.leastUsedStrategy);
      this.lastUsedStrategy = this.leastUsedStrategy;
      this.switchStrategy = this.avoidLastStrategy;

    } else {
      // Change between LeastUsed & AvoidLast strategy from round 4 onward
      if (this.stats.getAiWinStatus()) {
        // Uses last used strategy if won last round
        this.colourGetter.setStrategy(lastUsedStrategy);

      } else {
        // Uses other strategy if lost last round
        this.colourGetter.setStrategy(switchStrategy);

        // Changes the strategy to use for the next round
        Strategy switcher = this.switchStrategy;
        this.switchStrategy = this.lastUsedStrategy;
        this.lastUsedStrategy = switcher;
      }
    }

    return this.colourGetter.getColour();
  }
}
