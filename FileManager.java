/**
* Name: Lydia Girma
* File: FileManager.java
* Description: This file reads and organizes the word list files to a WordDictionary and writes the words back out to the file.
* 
* Inputs: A string that holds the file path and for writing to a file, the word that is the parameter of a String 
* Outputs: The words that are written to the file in my final project or the words that are in the wordDictionary
*
*
*/


/*  Change Log:
# ------------------------------------------------------------------------------------------------------------------------------
# 8 July 26     Creation of File Manager File
# 10 July 26    Added utilities to reading for a file Scanner and file Writing
# 17 July 26    Wrote methods that can read words in the file
# 25 July 26    Brushed up Methods and addded needed information so the Leaderboard txt file could look more cleaner
# 26 July 26    Added additional commentary to provide background on the file organizing word list files to a Word Dictionary
# ------------------------------------------------------------------------------------------------------------------------------
*/

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner; 

public class FileManager{
// Custom class that manages the files particularly the word txt files that are used, like reading the words from the file, writing the words to the file, and updating the file with new words. 

// Reads words from the text file and adds each word to the WordDictionary object that is called dictionary.
// Maintains file errors if the file is not found and unavailable.
public static void readWordsInFile(String filePath, WordDictionary dictionary){
 try{
    File file = new File(filePath);
    Scanner fileReader = new Scanner(file);
    while(fileReader.hasNextLine()){
        String words = fileReader.nextLine();
        dictionary.addWord(words);
    }
    fileReader.close();
} catch(FileNotFoundException e){
    System.out.println("Word file is not found" + filePath);
}

}
// Writes the player's game results for the Crossword Search
// The game results include : player's name, difficulty level and their score.
// These new results are appended to the file without the deletion of data that was there beforehand.
public static void writeWordsToFile(String filePath, String playerName, int score, int difficulty){
    try{
        FileWriter writer = new FileWriter(filePath, true);
        writer.write("----- Crossword Search Results -----------");
        writer.write("\nPlayer :  " + playerName);
        writer.write(System.lineSeparator());
       
        writer.write("Difficulty:" + difficulty);
        writer.write(System.lineSeparator());
        writer.write("Score: " + score);
        writer.write(System.lineSeparator());
        writer.write("==================================");
        writer.write(System.lineSeparator());
        writer.close();
    } catch(IOException writingError){
        System.out.println("Error in writing to file.");
    }
}
// This method clears all of the leaderboard data through overwriting the leaderboard.txt file 
// This method works to reset the file so a new crossword game result can be stored.
public static void clearLeaderboard(){
    try (FileWriter writer = new FileWriter("leaderboard.txt", false)){
        writer.write("");
        System.out.println("Leaderboard has been cleared");
    } catch(IOException error){
        System.out.println("Unable to clear leaderboard.");
    }
    }
}
