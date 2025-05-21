package nz.ac.auckland.se281.strategies;

import nz.ac.auckland.se281.model.Colour;

public class ColourGetter {
  private Strategy currentStrategy;

  public ColourGetter(Strategy strategy) {
    this.currentStrategy = strategy;
  }

  public void setStrategy(Strategy strategy) {
    this.currentStrategy = strategy;
  }

  public Colour getColour() {
    return this.currentStrategy.getColour();
  }
}
