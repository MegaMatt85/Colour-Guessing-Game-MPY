package nz.ac.auckland.se281.difficulties;

import nz.ac.auckland.se281.Main.Difficulty;

public class AIFactory {
  
  public static AI createAI(Difficulty difficulty) {
    // Returns the respective AI instance depending on the difficulty chosen
    switch (difficulty) {
      case EASY:
        Easy easyAI = new Easy();
        return easyAI;
      case MEDIUM:
        Medium mediumAI = new Medium();
        return mediumAI;
      case HARD:
        Hard hardAI = new Hard();
        return hardAI;
    }
    
    return null;
  }
}
