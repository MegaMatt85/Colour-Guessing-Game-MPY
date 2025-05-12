package nz.ac.auckland.se281.difficulties;

import nz.ac.auckland.se281.Main.Difficulty;

public class AIFactory {
  public static AI createAI(Difficulty difficulty) {
    switch (difficulty) {
      case EASY:
        Easy EasyAI = new Easy();
        return EasyAI;
      case HARD:
        break;
      case MEDIUM:
        break;
      default:
        break;
      
    }
    return null;
  }
}
