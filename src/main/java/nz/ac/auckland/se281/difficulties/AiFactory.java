package nz.ac.auckland.se281.difficulties;

import nz.ac.auckland.se281.Main.Difficulty;

public class AiFactory {
  
  public static Ai createAi(Difficulty difficulty) {
    // Returns the respective AI instance depending on the difficulty chosen
    switch (difficulty) {
      case EASY:
        EasyAi easyAi = new EasyAi();
        return easyAi;
      case MEDIUM:
        MediumAi mediumAi = new MediumAi();
        return mediumAi;
      case HARD:
        HardAi hardAi = new HardAi();
        return hardAi;
    }

    return null;
  }
}
