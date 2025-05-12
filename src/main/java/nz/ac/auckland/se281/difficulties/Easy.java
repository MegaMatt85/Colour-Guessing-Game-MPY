package nz.ac.auckland.se281.difficulties;

import nz.ac.auckland.se281.model.Colour;

public class Easy implements AI{

  @Override
  public Colour chooseColour() {
    Colour colourChosen = Colour.getRandomColourForAi();
    return colourChosen;
  }

  @Override
  public Colour guessColour() {
    Colour colourGuessed = Colour.getRandomColourForAi();
    return colourGuessed;
  }
  
}
