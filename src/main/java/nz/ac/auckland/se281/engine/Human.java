package nz.ac.auckland.se281.engine;

import nz.ac.auckland.se281.cli.MessageCli;
import nz.ac.auckland.se281.cli.Utils;
import nz.ac.auckland.se281.model.Colour;

public class Human {
  private String name;
  private Colour chosenColour;
  private Colour guessedColour;

  public Human(String name) {
    this.name = name;
  }

  public String getName() {
    return name;
  }

  public void askColours() {
    // Prints message asking human to input colours
    MessageCli.ASK_HUMAN_INPUT.printMessage();
    
    // Prints error message for invalid colours until valid inputs entered
    while (true) {
      // Recieves inputted colours from the human and checks if they are valid
      String input = Utils.scanner.nextLine();
      String[] colours = input.split(" ");

      // Sets the human's chosen and guessed colours
      if (areColoursValid(colours)) {
        this.chosenColour = Colour.fromInput(colours[0]);
        this.guessedColour = Colour.fromInput(colours[1]);
        break;
        // return new Colour[] {Colour.fromInput(colours[0]), Colour.fromInput(colours[1])};
      }

      // Displays an error message if the human does not enter valid colours
      MessageCli.INVALID_HUMAN_INPUT.printMessage();
    }

    // return new Colour[] {this.chosenColour, this.guessedColour};
  }

  public Colour getChosenColour() {
    return this.chosenColour;
  }

  public Colour getGuessedColour() {
    return this.guessedColour;
  }

  // Checks if the user has inputted 2 valid colours
  private boolean areColoursValid(String[] colours) {
    // Check that 2 arguments have been entered
    if (colours.length != 2) {
      return false;
    }

    // Checks if inputs are valid colours
    if ((colours.length == 2) 
      && (Colour.fromInput(colours[0]) != null)
      && (Colour.fromInput(colours[1]) != null)) {
      return true;
    }

    return false;
  }
}
