package nz.ac.auckland.se281.difficulties;

import nz.ac.auckland.se281.model.Colour;
import nz.ac.auckland.se281.strategies.ColourGetter;
import nz.ac.auckland.se281.strategies.Strategy;
import nz.ac.auckland.se281.strategies.RandomStrategy;

public class Easy implements AI {
  private Strategy randomStrategy= new RandomStrategy();

  @Override
  public Colour chooseColour() {
    ColourGetter colourGetter = new ColourGetter(this.randomStrategy);
    return colourGetter.getColour();
  }

  @Override
  public Colour guessColour() {
    ColourGetter colourGetter = new ColourGetter(this.randomStrategy);
    return colourGetter.getColour();
  }
  
}
