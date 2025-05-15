package nz.ac.auckland.se281.difficulties;

import nz.ac.auckland.se281.model.Colour;
import nz.ac.auckland.se281.strategies.ColourGetter;
import nz.ac.auckland.se281.strategies.RandomStrategy;
import nz.ac.auckland.se281.strategies.Strategy;

public class Medium implements AI {
  private Strategy randomStrategy= new RandomStrategy();
  private ColourGetter colourGetter = new ColourGetter(this.randomStrategy);

  @Override
  public Colour chooseColour() {
    return this.colourGetter.getColour();
  }

  @Override
  public Colour guessColour() {
    return this.colourGetter.getColour();
  }
  
}
