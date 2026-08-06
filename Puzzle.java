/* Name: Lydia Girma
 * 
 * File: Puzzle.java
 * 
 * Description: Prompts the end user for the player's name, displays the main menu options, and shows the chosen game mode
 * 
 * Inputs: Player name and menu selection through the terminal
 * Outputs: The console menu text
 * 
 * 
 */


/* Change Log:
# -----------------------------------------------------------
# 5 July 26 Creation of Puzzle File - Created private data fields for wordToGuess and maxAttempts
# 6 July 26 Added constructors and getters for the word puzzle 
# 11 July 26 Added abstract playGame() method so each subclass can be able to implement it

*/

public abstract class Puzzle{
    // Custom class for the puzzle of the wordle game, like the word to guess, the number of attempts, the number of letters in the word, etcera.
    private String wordToGuess;
    private int maxAttempts;
    
    public Puzzle(String wordToGuess, int maxAttempts){
        this.wordToGuess = wordToGuess;
        this.maxAttempts = maxAttempts;
    }

    public String getWordToGuess(){
        return wordToGuess;
    }
    public int getMaxAttempts(){
        return maxAttempts;
    }
    // Every subclass in my final project needs to implement the play() logic 
    public abstract void playGame();
}

