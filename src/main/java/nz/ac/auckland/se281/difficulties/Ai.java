package nz.ac.auckland.se281.difficulties;

import nz.ac.auckland.se281.engine.GameStats;
import nz.ac.auckland.se281.model.Colour;

public interface Ai {
  Colour chooseColour();

  Colour guessColour();
  
  void updateStats(GameStats stats);
}
