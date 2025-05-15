package nz.ac.auckland.se281.strategies;

import nz.ac.auckland.se281.model.Colour;

public class Strategise {
  Strategy currentStrategy;

  public Strategise(Strategy strategy) {
    this.currentStrategy = strategy;
  }

  public void setStrategy(Strategy strategy) {
    this.currentStrategy = strategy;
  }

  public Colour getColour() {
    return this.currentStrategy.getColour();
  }
}
