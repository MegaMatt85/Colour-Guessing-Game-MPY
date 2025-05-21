package nz.ac.auckland.se281.difficulties;

import nz.ac.auckland.se281.Main.Difficulty;

public class AiFactory {
  
  public static Ai createAI(Difficulty difficulty) {
    // Returns the respective AI instance depending on the difficulty chosen
    switch (difficulty) {
      case EASY:
        EasyAi easyAI = new EasyAi();
        return easyAI;
      case MEDIUM:
        MediumAi mediumAI = new MediumAi();
        return mediumAI;
      case HARD:
        HardAi hardAI = new HardAi();
        return hardAI;
    }

    return null;
  }
}
