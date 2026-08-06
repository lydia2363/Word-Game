/**
 * Name: Lydia Girma
 * 
 * File: Constants.java
 * Description: This is the file where reused across game modes 
 * including the maximum attempts, the size of grids, file paths and more.
 * 
 * Inputs: NONE
 * Outputs: NONE
 * 
 * 
 * 
 */

/* Change Log:
# -----------------------------------------------------------
# 03 July 26    Creation of Game Manager File

# 09 July 26    Created constant data fields for rows and columns for the grid based puzzle, 
#               and constants for the length of the word in the wordle program and the maximum of attempts
# 
#13 July 26    Created a constant data field for the wordSearch words txt file
#
# 28 July 26    Added commentary to provide a backrgound of what constants are used in the Word Game Application

# 31 July 26    Modified contents of the Constants.java file and removed variables that were unused
*/


public class Constants{
    //The constant for the word length of a wordle guess
    public static final int WORD_LENGTH = 5; 
    // The constant for maximum attempts used in WORDLE
    public static final int MAX_ATTEMPTS = 6;
    // The constant for the word list file 
    public static final String WORD_FILE = "wordleWords.txt"; 
    // The constant for the Crossword search word list file
    public static final String WORDSEARCH = "wordSearchWords.txt"; 
    

}