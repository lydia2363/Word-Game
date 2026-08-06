/* Name: Lydia Girma
 * 
 * File: Input Validation
 * Description: Validates whether users input is following the game rules based on the chosen game mode before the game moves to the next option 
 * 
 * Inputs: String that needs to be checked
 * Outputs: Boolean (True or false) - dependent on the input that the user enters being valid or not valid
 * 
 * 
 */




/* Change Log: 
# -----------------------------------------------------------
# 6 July 26 Creation - added isValidInput(), this method essentially checks to see if the word matches the Wordle-length 
# 7 July 26 Added isAlphabet method() for checking if the character is a Letter which denies numbers and symbols from being used in guesses.
*/


public class InputValidation{
// A Custom class for the input validation of the game, checks if the input is valid or not, and if not, prompts the user to enter a valid input.
//Checks if the guess is a valid input for the wordle 
public static boolean isValidInput(String guess){
    if(guess.length() !=5){
        return false;
    }
    return true;
}

public static boolean isAlphabet(String word){
// Iterates through each character to check if the character is deemed as a letter
// checks if the Character is a letter before accepting the users guess

for(int index = 0; index < word.length(); index++){
    if(!Character.isAlphabetic(word.charAt(index))){
        return false;

    }
}
return true;
}
}