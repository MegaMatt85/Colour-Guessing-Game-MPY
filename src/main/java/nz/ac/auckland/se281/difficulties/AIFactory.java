package nz.ac.auckland.se281.difficulties;

import nz.ac.auckland.se281.Main.Difficulty;
import nz.ac.auckland.se281.engine.GameStats;

public class AIFactory {
  
  public static AI createAI(Difficulty difficulty, GameStats stats) {
    // Returns the respective AI instance depending on the difficulty chosen
    switch (difficulty) {
      case EASY:
        Easy easyAI = new Easy();
        return easyAI;
      case MEDIUM:
        Medium mediumAI = new Medium(stats);
        return mediumAI;
      case HARD:
        Hard hardAI = new Hard(stats);
        return hardAI;
    }
    return null;
  }
}
