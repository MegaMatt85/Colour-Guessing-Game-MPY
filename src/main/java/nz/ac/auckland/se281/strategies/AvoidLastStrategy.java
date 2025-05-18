package nz.ac.auckland.se281.strategies;

import java.util.List;
import nz.ac.auckland.se281.engine.GameStats;
import nz.ac.auckland.se281.model.Colour;

public class AvoidLastStrategy implements Strategy {
  private GameStats stats;

  public AvoidLastStrategy(GameStats stats) {
    this.stats = stats;
  }

  @Override
  public Colour getColour() {
    // Gets the last colour the human chose
    // List<Colour> chosenColours = this.stats.getHumanChosenClrs();
    // Colour lastChosenColour = chosenColours.get(chosenColours.size() - 1);
    Colour lastChosenColour = this.stats.getHumanLastUsedClr();

    // Returns a random colour
    Colour colour = Colour.getRandomColourExcluding(lastChosenColour);
    return colour;
  }
  
}
