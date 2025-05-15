package nz.ac.auckland.se281.strategies;

import nz.ac.auckland.se281.model.Colour;

public class RandomStrategy implements Strategy {

  @Override
  public Colour getColour() {
    // Returns a random colour
    Colour colourChosen = Colour.getRandomColourForAi();
    return colourChosen;
  }
  
}
