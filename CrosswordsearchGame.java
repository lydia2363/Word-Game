/* Name: Lydia Girma
 * 
 * File: CrosswordsearchGame.java 
 * Description: Prompts the end user for the player's name, displays the main menu options, and shows the chosen game mode
 * 
 * Inputs: 
 * Player name 
 * Player Word Selections
 * 
 * Outputs: 
 * Crossword search grid
 * Player progress
 * Final score of Player
 * Updates leaderboard
 * 
 */

/* Date Description
# -----------------------------------------------------------
# 3 July 26 Creation of Word Search Game File
# 8 July 26 Added 2D array logic that displays the 4 by 4 grid
# 8 July 26 Creation of txt file - Should display the leaderboard with clear and descriptive statements,
# 13 July 26 Crossword Search Leaderboard, Layout for Crossword Search Leaderboard
# 15 July 26 Updated show grid method to have the random int bound of 26
# 18 July 26 Added methods that load words from the wordSearchWords.txt file
# 21 July 26 Updated show grid method so the letters in the wordSearchWords.txt file cannot be overwritten
# 21 July 26 Added FileWriter functionality to save the player names and scores to the leaderboard.txt file after the player is done with the game 
*/

import java.util.Random;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;


public class CrosswordsearchGame{
// Class for the representation of the Crossword Search game 
// Game logic, word management and the grid layout, 
// player User Interface interaction, and leaderboard functionality
   
    private static final String WordSearch = "wordSearchWords.txt";
    private ArrayList<String> words;
    private ArrayList<String> foundWords;
    private int difficulty;

    private char[][] grid;
    private int rows;
    private int columns;
    private Random random;
    private Scanner user_Input;

    // Builds a new Crosswordsearch game by maintaining the grid size, difficulty level, random generating, word lists and the input of the user using Scanner.
    public CrosswordsearchGame(int rows, int columns, int difficulty){
        this.rows = rows;
        this.columns = columns;
        this.grid = new char[rows][columns];
        this.random = new Random();
        words = new ArrayList<>();
        user_Input = new Scanner(System.in);
        foundWords = new ArrayList<>();
        this.difficulty = difficulty;
    }
    // Getter: returns the current score of the player from the number of words they found correctly
    public int getScore(){
        return foundWords.size();
    }
    //Getter: returns the difficulty level that the player chooses for the crossword search game
    public int getDifficulty(){
        return difficulty;
    }
    //Fills the grid with words and display the grid, 
    // Checks to see if the player has found all the words located in the grid.

    public void fillGrid(){
        for(int row = 0; row < rows; row++){
            for(int column = 0; column < columns ; column++){
                if(grid[row][column] == '\0'){
                    grid[row][column] = (char) ('A' + random.nextInt(26));
               
            }
            }
        }
        }
        // Locate hidden words into the grid before calling the method
        // Allows for leftover empty spots for letters to fill

        // Prints the grid for letters based on one row with each line 
       
        public void showGrid(){
            for(int row = 0; row < rows; row++){
                for(int column = 0; column < columns; column++){
                        System.out.print(grid[row][column] + " ");
                }
                    System.out.println("");
                }                       
            }
        
        /*
        * Loads the crossword words from the wordSearchWords.txt file
        * Each word is then converted as uppercase and added to the list for words
        * Any lines that contain a hastag(#) or considered as blank are skipped. 
        */
        public void loadWords(){
            try{
                Scanner file = new Scanner(new File(WordSearch));
                while(file.hasNextLine()){
                    String word = file.nextLine().toUpperCase().trim();
                    
                    if(word.startsWith("#")){
                        continue;
                    }
                    if(word.isEmpty()){
                        continue;
                    }
                    words.add(word);
                }

                file.close();
            } catch (FileNotFoundException error){
                System.out.println("File Not Found.");
            }
        }
        
        
        /*
        * Positions each selected crossword into the 4 by 4 grid
        * Every word in the wordSearchword txt file is assigned to a different row, 
        * until all selected words are completely added.
        */
        public void placeAllWords(){
            for(String word : new ArrayList<>(words)){
               boolean placedWord = false;
               int attempts = 0;
               //Randomly selects whether the word search is horizontal or vertical
              while(!placedWord  && attempts < 20000){
                Position direction = getRandomPosition();
                int row = 0;
                int column = 0;

                if(difficulty == 1){
                    if(random.nextBoolean()){
                        direction = Position.HORIZONTAL;
                        row = random.nextInt(rows);
                        column = random.nextInt(columns - word.length() + 1);

                } else {
                    direction = Position.VERTICAL;
                    row = random.nextInt(rows - word.length() + 1);
                    column = random.nextInt(columns);
                }
                } else{
                    direction = getRandomPosition();
                    if(direction == Position.HORIZONTAL){
                        row = random.nextInt(rows);
                        column = random.nextInt(columns - word.length() + 1);
                } else if(direction == Position.VERTICAL){
                    row = random.nextInt(rows - word.length() + 1);
                    column = random.nextInt(columns);
                    } else if(direction == Position.DIAGONAL_DOWNWARDS){
                        row = random.nextInt(rows - word.length() + 1);
                        column = random.nextInt(columns - word.length() + 1);
                    } else if(direction == Position.DIAGONAL_UPWARDS){
                        row = random.nextInt(rows - word.length() + 1) + word.length() - 1;
                        column = random.nextInt(columns - word.length() + 1);
                    }
                }
                placedWord = placeWord(word, row, column, direction);
                attempts++;
            }
            if(!placedWord){
                System.out.println("Could not place word: " + word);
            }
    }
         fillGrid();
    }
            
        //Prompts the player to enter the word that they had found in the crossword search
        // Makes the users input from lowercase to uppercase to match the same formatting for the crossword search then returns that word
        public String getPlayerSelection(){
            System.out.println("Enter Found Word: ");
            String wordSelected = user_Input.nextLine().trim().toUpperCase();
            return wordSelected;
        }
        /*
        * Checks if the players word is existing in the crossword search. 
        * If the word is already found by the user, the player sees the message
        * "You already found this word!", the duplicate word is not counted to their score.
        * 
        * Paramters:
        * - String selectedWord : The word that is entered by the player
        * 
        * Returns: 
        * - TRUE (if the word is considered valid and has not been found)
        * - FALSE (if the word is considered not valid or has not been found)
        */
        
        public boolean validateSelection(String selectedWord){
            selectedWord = selectedWord.toUpperCase().trim();
            
            if(foundWords.contains(selectedWord)){
                System.out.println("You already found this word!");
                return false;
            }  
            if(SearchAlgorithms.linearSearch(words, selectedWord)){ 
                foundWords.add(selectedWord);
                return true;
            }
            return false;
        }
        /*
        * Randomly looks through a specific number of unique words from 
        *the word list to build a crossword puzzle.
        *
        * Parameter:
        * wordInCrossWord : The word that is entered into the console log by the player.
        */
        public void chooseWords(int wordsInCrossWord){
            ArrayList<String> selectedWords = new ArrayList<>();
            ArrayList<String> dictionaryWords = new ArrayList<>();
            for(String word : words){
                if(word.length() <= rows && word.length() <= columns){
                    dictionaryWords.add(word);
                }
            }
            
            while(selectedWords.size() < wordsInCrossWord && selectedWords.size() < dictionaryWords.size()){
                int randomIndex = random.nextInt(dictionaryWords.size());
                String word = dictionaryWords.get(randomIndex);
                
                 if(!selectedWords.contains(word)){
                    selectedWords.add(word);
                }
                
            }
            words = selectedWords;
        }
        /*
        * Validates whether every word in the crossword is found through comparing 
        * the total number of words by the number of found words by the player.
        * 
        * Returns:
        * true if all the words in the crossword search are found
        * false if not all the words in the crossword search are found
        */
        public boolean allWordsFound(){
            return foundWords.size() == words.size();
        }

        /*
        * Saves the name of the player and final score to the
        * leaderboard txt file after the game is done.
        */
        public void saveScore(String playerName){
            try{
                FileWriter file = new FileWriter("leaderboard.txt", true);
                file.write("Player: " + playerName + " | Difficulty:" + difficulty + "| Score:" + foundWords.size() + "/" + words.size() + "\n");
                file.close();
            } catch(IOException error){
                System.out.println("Player score could not be saved");
            }
        }
        /*
        * Operates the crossword search game by displaying the grid, 
        * accounting for player guesses, tracking player scores and 
        * saving the final score when all words are determined as found.
        *  
        */
        public void playGame(String playerName){
            System.out.println("Welcome to the Cross Word Search!");
            while(!allWordsFound()){
                showGrid();
                String answer = getPlayerSelection();

                if(validateSelection(answer)){
                    System.out.println("\nCorrect! You found: " + answer);
                } else{
                    System.out.println("\nSorry, that word was not found in the crossword search");
                }
                System.out.println("\n Words found :" + foundWords.size() + "/" + words.size());
            }
            System.out.println("\nCongratulations! You found all of the words in the Cross Word Search Game :)");
            saveScore(playerName);
        }
        // Expresses the possible directions that a word can be positioned in the word search grid
        // Words can be in a horizontal, vertical, or diagonal position whether it is upwards or downwards.
        public enum Position{
            //Positions the word from the left to the right in the grid
            HORIZONTAL,
            //Positions the word from the top to the bottom down in the grid 
            VERTICAL,
            //Positions the word diagonally from the bottom left to the top right of the grid
            DIAGONAL_UPWARDS,
            //Positions the word diagonally from the top left to the bottom right of the grid
            DIAGONAL_DOWNWARDS
        }
        //This method finds a random position for placing the words in the crossword search 
        // The modes include easy, medium and hard
        // The easy mode uses horizontal and vertical placement
        // Medium and Hard modes use horizontal, vertical placement and diagonal placement for difficulty
        public Position getRandomPosition(){
            // Easy mode for word search uses only horizontal and vertical positions
            if(difficulty == 1){
                if(random.nextBoolean()){
                    return Position.HORIZONTAL;
                } else{
                    return Position.VERTICAL;
                } 
            } else if(difficulty == 2){
                //Medium mode mainly includes horizontal, vertical and diagonal placement for each word
               return Position.values()[random.nextInt(4)];
           
        } else{
              return Position.values()[random.nextInt(Position.values().length)];
        }
    }
    //The method placeWord(String word, int row, int column, Position position) positions a word, randomly given at a specific row, column, and direction. 
    // Checks if the word can be held within the grid boundaries to prevent overlapping words that are not matching with the grid rules.
    // Returns true if the word is correctly placed in the grid and false if the placement is invalid.
        public boolean placeWord(String word, int row, int column, Position position){
            word = word.toUpperCase();
            if(position == Position.HORIZONTAL){
                if(column + word.length() > columns){
                    return false;
                }
                for(int index = 0; index < word.length(); index++){
                    char currentLetter = grid[row][column + index];
                    char newLetter = word.charAt(index);
                    
                    if(currentLetter != '\0' && currentLetter != newLetter){
                            return false;
                    }
                }
                for(int index = 0; index < word.length(); index++){
                    grid[row][column + index] = word.charAt(index);
                }
            } else if(position == Position.VERTICAL){
                if(row + word.length() > rows){
                    return false;
                }
                for(int index = 0; index < word.length(); index++){
                    char currentLetter = grid[row + index][column];
                    char newLetter = word.charAt(index);
                    
                    if(currentLetter != '\0' && currentLetter != newLetter){
                        return false;
                    }
                }
                for(int index = 0; index < word.length(); index++){
                    grid[row + index][column] = word.charAt(index);
                }
            } else if(position == Position.DIAGONAL_DOWNWARDS){
                if(row - word.length() > rows || column + word.length() > columns){
                    return false;
                }
                for(int indexValue = 0; indexValue < word.length(); indexValue++){
                    char existingLetter = grid[row + indexValue][column + indexValue];
                    char placedLetter = word.charAt(indexValue);

                    if(existingLetter != '\0' && existingLetter != placedLetter){
                        return false;
                    }
                }
                for(int index = 0; index < word.length(); index++){
                    grid[row + index][column + index] = word.charAt(index);
                }
            
            } else if(position == Position.DIAGONAL_UPWARDS){
                if(row - word.length() + 1 < 0 || column + word.length() - 1 >= columns){
                    return false;
                }
                for(int checker = 0; checker < word.length(); checker++){
                    char letterInGrid = grid[row - checker][column + checker];
                    char letterWord = word.charAt(checker);

                    if(letterInGrid != '\0' && letterInGrid != letterWord){
                        return false;
                    }
                }
                for(int index = 0; index < word.length(); index++){
                    grid[row - index][column + index] = word.charAt(index);
                }
            }
            return true;
        }
        // Tests if the selected word is exisiting in the current word list through a linear search algorithm 
        // Shows a message pertaining to if the word is included in the word Search dictionary.
        public void testLinearSearch(String word){
            if(SearchAlgorithms.linearSearch(words, word.toUpperCase())){
                System.out.println(word + "exists in current puzzle word list.");
            } else{
                System.out.println(word + "does not exist in the current puzzle word list.");
            }
        }
        // Shows all words that are held in the current world search puzzle 
        // Used strictly for testing and checking that the correct number of words are chosen after the grid is loaded.
        public void showSelectedWords(){
            System.out.println("Current Words in Word Search: ");
            for(String word : words){
                System.out.println(word);
            }
        }
}
        

    
