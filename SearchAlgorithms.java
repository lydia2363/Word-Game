/* Name: Lydia Girma
 * 
 * File: SearchAlgorithms.java
 * Description: This file is where custom searched algorithms are used to validate guesses that may or may not be written without built-in searches.
 * 
 * Inputs: Array that searches to find a target value
 * Outputs: The index of the found letter or word, or a boolean (true/false) based on the condition passing the case or not passing the case
 * 
 * 
 */


/* Date Description
# -----------------------------------------------------------
# 10 July 26 Creation of Search Algorithms File - class creation only 
# 16 July 26 Static Method that searches through a word 
# 21 July 26 Added Comments for the Search Algorithms file
# 31 July 26 Updated Comments for linear search and returning statements
*/
import java.util.ArrayList;

public class SearchAlgorithms{
    // This is a class that contains the search algorithms that are used in the game. 
    // Linear search is primarily used to find words in the wordSearchWords list.

    /*
    * Utilizes linear search to check if a word is exisitng in a word list.
    * 
    * Returns true if the word is used in the wordSearchWords, returns false otherwise
    * 
    * This method returns true if the word is located in the list but in other cases,
    * it returns false if the word is non-exisient.
    */
    public static boolean linearSearch(ArrayList<String> words, String position){
        position = position.toUpperCase();
        
        for(String word : words){
            if(word.equals(position)){
                return true;
            }
        }
        return false;
    }
}

