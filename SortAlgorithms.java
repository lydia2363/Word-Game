/**
 * Name: Lydia Girma
 * File: SortAlgorithms.java
 * 
 * Description: A sorting algorithm that is made without utilities used to showcase the word bank in alphabetical order without a sorter.
 * 
 * Inputs: Arrays of Strings that can be sorted
 * Outputs: The same arrays that are sorted in accordance to where they correspond in the alphabet
 */



/* Change Log: 
# ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
#8 July 26 Creation of Sort Algorithms File - class only                                                                                                                                                |
--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
# 20 July 26 Wrote out comments for Sorting Algorithms file and created method stubs                                                                                                                    |
--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
# 24 July 26 Utilized the Bubble Sort algorithm to organize the word lists in an alphabetic order.                                                                                                      |
# Tested the sorting logic and used sorting for the Word Seach and Wordle games!                                                                                                                        |
--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
# 25 July 26 Utilized the Selection Sort algorithm for sorting the word lists.                                                                                                                          |
# Updated Variable names so the structure of the SortAlgorithm file would be understandable                                                                                                             |
--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
# 26 July 26 Completed the Score sorting method to position player scores from highest to lowest.                                                                                                       |
# Tested out the sorting methods with sample data, reviewed the algorithms to see if they operate correctly with ArrayLists                                                                             |
--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
# 27 July 26 Finalized SortAlgorithm file                                                                                                                                                             |
# Updated comment sections, improved code structure, and maintained the sorting methods with the other project classes and the ScoreBoard and WordDictionary.                                           |
--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|

*/
import java.util.ArrayList;

public class SortAlgorithms{
    //This class holds the sorting algorithms that are used in the word search game and the wordle game, like bubble sort, selection sort, insertion sort, and quick sort. 
    /*
    * Sorts the list of words in an alphabetic process using the bubble sort algorithm
    */
    public static void bubbleSort(ArrayList<String> words){
        for(int pass = 0; pass < words.size() - 1; pass++){
            for(int currentIndex = 0; currentIndex < words.size() - 1; currentIndex++){
                String currentWord = words.get(currentIndex);
                String nextWord = words.get(currentIndex + 1);

            if(currentWord.compareTo(nextWord) > 0){
                words.set(currentIndex, nextWord);
                words.set(currentIndex + 1, currentWord);
            }

          }
        }
    
    }
    /*
    * Sorts a list of words in an alphabetical process using Insertion sort algorithm
    */
    public static void selectionSort(ArrayList<String> words){
        //Should implement selection sort in method to select a word
    for(int currentDirection = 0; currentDirection < words.size() - 1; currentDirection++){
        int smallestWordIndex = currentDirection;

    for(int searchPosition = currentDirection + 1; searchPosition < words.size(); searchPosition++){
        if(words.get(searchPosition).compareTo(words.get(smallestWordIndex)) < 0){
            smallestWordIndex = searchPosition;
        }
        }
    }
    }
    
    /*
    * Sorts players scores in accordance from highest scores to lowest scores
     */
    public static void sortScores(ArrayList<Integer> scores){
        // Should sort players scores accordingly from highest to lowest
    for(int currentPosition = 0; currentPosition < scores.size() - 1; currentPosition++){
        int highestScoreIndex = currentPosition;

        for(int searchPosition = currentPosition + 1; searchPosition < scores.size(); searchPosition++){
            if(scores.get(searchPosition) > scores.get(highestScoreIndex)){
                highestScoreIndex = searchPosition;
            }
        } 
        int currentScore = scores.get(currentPosition);
        int highestScore = scores.get(highestScoreIndex);

        scores.set(currentPosition, highestScore);
        scores.set(highestScoreIndex, currentScore);
    }
    }

}