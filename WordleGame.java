/**
 * Name: Lydia Girma
 * File: WordleGame.java
 * 
 * Description: A mock wordle game. The player attempts to guess a randomly selected word from the wordleWords.txt file within 6 attempts. The class checks the user input, provides feedback after the user's guesses, and states whether the player wins or loses, displaying the results of the end of the game.
 */

/* Change Log:
# -----------------------------------------------------------
# 3 July 26     Creation of WordleGame file – represents a 4X4 Matrix
# 5 July 26     Imported the utility for scanner to read the end user's and player's guesses
# 11 July 26    Implemented playGame() and utilized @Override so it is used directly in Puzzle's abstract method
# 13 July 26    Wrote the playGame() method to to store user attempts, guess-checking, feedback, win loss output and added a helper method that evaluates the guesses of the user
# 13 July 26    Wrote the playGame() method to to store user attempts, guess-checking, feedback, win loss output and added a helper method that evaluates the guesses of the user
# 25 July 26    Added input to constructor to hold Scanner from the Main file to prevent issues with Scanner
# 26 July 26    Added validation for input length so five-letter words can be required
# 27 July 26    Added an exit when the correct word is guessed
# 28 July 26    Held the player's winning status through the correctWord boolean variable
# 28 July 26    Updated commentary and java documentation for code in the WordleGame file 
*/

import java.util.Scanner;

public class WordleGame extends Puzzle{
//Custom class for the wordle game
private boolean correctWord;
private Scanner input;
private boolean gameWon;

/**
* Constructor builds a new instance of the WordleGame with a answer that is hidden and input scanner.
* The game is set to the maximum attempts allowed from the Constants.MAX_ATTEMPTS
* The variables contain the correct word and gameWon which are defaulted to the boolean values of false until the player wins the game.
* @param answer the scrambled word the player needs to get
* @param input  the Scanner object that permits the computer to read the user guesses
*/


public WordleGame(String answer, Scanner input){
    super(answer, Constants.MAX_ATTEMPTS); 
    this.correctWord = false;
    this.input = input;
    gameWon = false;
}

/**
 * Utilizes the main game while loop for Wordle
 * 
 * Asks the user to enter a guess for the 5 letter word, checks the length of the input and character limits,
 * provides the user with feedback that is based on their attempt and if they got the word or not, 
 * counts the attempts until the player gets the word or loses and runs out of attempts.
 * 
 * 
 */
@Override
public void playGame(){
    //Method primarily used to play Wordle game, where the user is prompted to guess the word and the game checks if they guess correctly or not.
    String answer = getWordToGuess().toUpperCase().trim();
    // Prompts the user to Guess the 5 LETTER WORD similar to the how the game of Wordle works.
    System.out.println("Guess the " + Constants.WORD_LENGTH + " LETTER WORD! ");
    // Default starting point for the attempts used, since it starts at the value of 1.
    int attemptsUsed = 1;
    while(attemptsUsed <= getMaxAttempts()){
        System.out.println("\n Attempt " + attemptsUsed + " of " + getMaxAttempts() + " : ");

    //Validation for un-needed input instead of using an unnecessary attempt on the program 
    String guess = input.nextLine().toUpperCase().trim();

    if( guess.length() != Constants.WORD_LENGTH || !InputValidation.isValidInput(guess) || !InputValidation.isAlphabet(guess)){
        System.out.println("Guess is currently invalid. ENTER A " + Constants.WORD_LENGTH + "LETTER WORD ONLY USING LETTERS");
        continue;
    }
    System.out.println(evaluateGuess(guess, answer));

    if(guess.equals(answer)){
        correctWord = true;
        break;
    }
    attemptsUsed++;
    }
    if(correctWord){
        System.out.println("\n Congrats! You solved the wordle, The word was " + answer);
        gameWon = true;
        return;
    } else {
        System.out.println("\n OUT OF ATTEMPTS :(  The word was " + answer + ".");
    }
    
    //Write the get maximum attempts method 
    // read the guess with input.nextLine()
    //validate it with the method in the InputValidation file that uses the boolean isValidInput with the parameter holding guess
    //Comparison with the getWordToGuess method/function and give effective feedback
    // Exit the loop early if the users guess is correct 
    
   

}
// Compares the letter that the user guesses according to the answer and builds a string that outputs the feedback to the terminal
// CORRECT - Right letter, right position
// DISPLACED - Right letter, wrong position
// EXCLUDED - Letter is not in the word
// Write an evaluation method for the String guess 
// Refer to Phase 1 design document for pseudocode
private String evaluateGuess(String guess, String answer){
    StringBuilder userFeedback = new StringBuilder();
    int length = Constants.WORD_LENGTH;
    int[] remainingAnswerCounts = new int[26];

    // Count answer letters that are not exact matches
    for(int index = 0; index < length; index++){
        char answerLetter = answer.charAt(index);
        if(guess.charAt(index) != answerLetter){
            remainingAnswerCounts[answerLetter - 'A']++;
        }
    }

    for(int index = 0; index < length; index++){
        char guessedLetter = guess.charAt(index);
        if(guessedLetter == answer.charAt(index)){
            userFeedback.append(guessedLetter).append(":CORRECT ");
        } else if(remainingAnswerCounts[guessedLetter - 'A'] > 0){
            userFeedback.append(guessedLetter).append(":DISPLACED ");
            remainingAnswerCounts[guessedLetter - 'A']--;
        } else{
            userFeedback.append(guessedLetter).append(":EXCLUDED ");
        }
    }
    return userFeedback.toString();
}
/**
* Validates if the player has won the game
* 
* @return true if the player wins the game, if the user does not win the game,
* the boolean is false then they are out of attempts and lose the game and get no points
* 
*/
public boolean isGameWon(){
    return gameWon;
}
}