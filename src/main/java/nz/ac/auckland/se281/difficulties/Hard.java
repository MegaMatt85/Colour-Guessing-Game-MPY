package nz.ac.auckland.se281.difficulties;

import nz.ac.auckland.se281.engine.GameStats;
import nz.ac.auckland.se281.model.Colour;
import nz.ac.auckland.se281.strategies.ColourGetter;
import nz.ac.auckland.se281.strategies.RandomStrategy;
import nz.ac.auckland.se281.strategies.Strategy;

public class Hard implements AI{
  private Strategy randomStrategy= new RandomStrategy();
  private ColourGetter colourGetter = new ColourGetter(this.randomStrategy);
  private GameStats stats;

  public Hard(GameStats stats) {
    this.stats = stats;
  }

  @Override
  public Colour chooseColour() {
    return Colour.BLUE;
    //return this.colourGetter.getColour();
  }

  @Override
  public Colour guessColour() {
    return Colour.BLUE;
    //return this.colourGetter.getColour();
  }
  
}
