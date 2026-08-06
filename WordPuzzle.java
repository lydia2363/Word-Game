/*
* Name: Lydia Girma
*
* File: WordPuzzle.java
* Description: Forms and executes the Word Scramble Puzzle game. This class loads words from a text file, randomly selects and scrambles a world, prompts the current player to guess the original word, 
* and consistently tracks the attempts that are allowed. 
* This class is extending the abstract Puzzle class and utilizes the playGame() method which is overridden.
*
* Inputs : Player guesses entered through the Visual Studio code terminal and words that are loaded from the wordPuzzleWords.txt file
* 
* Outputs: The scrambled word, left over attempts, correct or incorrect guess statements, and final game results.
*
*/

/* Change Log:
# 15 July 26 - Created the WordPuzzle file and extended the file to the Puzzle Abstract Class
# 16 July 26 - Added methods to allow the file to load words from wordPuzzleWords.txt
# 17 July 26 - Utilized random word selection and wrote the scrambleWord() method
# 18 July 26 - Added the input for the player, guess validation checking processes, and defaulted the player to three attempts in the constructor
# 19 July 26 - Utilized the playGame() method and game functionality 
# 20 July 26 - Wrote case 3 for the Word Puzzle Game to the main menu catalog and tested the game
# 21 July 26 - Added additional game logic, corrected errors and worked on testing the Word Puzzle File 
# 26 July 26 - Added the chooseDifficultylevel() method so the user could decide how hard the word scramble puzzle would be
# 31 July 26 - Added comments to make the file descriptive and informative for the WordPuzzle Class
*/
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class WordPuzzle extends Puzzle{
    //Stores the file name that holds the list of the puzzle words.
    private static final String PUZZLE = "wordPuzzleWords.txt";
    // Stores the words that can be chosen for the word scramble puzzle.
    private ArrayList<String> words;
    //This allows the application to generate random wrods from the PUZZLE file word list to create different scrambled puzzles.
    private Random random;
    // Reads the user input from the console log for the game selection options and responses.
    private Scanner input;
    //Holds the difficulty level of the puzzle that the user selected.
    private int difficulty;
    //Holds the Player object currently playing the game. 
    private Player currentPlayer;
    // Determines whether the player has efficiently solved the word scramble puzzle.
    private boolean solved;
    // IDEA: Create A Word scramble Puzzle with a difficulty
    /*
    * Constructor: Constructed the Word Puzzle game by creating the word list, random number generator, 
    * and scanner for the player/users input.
    *
    */
    public WordPuzzle(int difficulty, Player currentPlayer){
        super("", 3);
        words = new ArrayList<>();
        random = new Random();
        input = new Scanner(System.in);
        this.difficulty = difficulty;
        this.currentPlayer = currentPlayer;
        solved = false;
    }
   
    /*
    * Reads through all of the puzzle words from the wordPuzzleWords.txt file and holds them in an Array List hidden from the player.
    * Ignores the comments in the txt file through the continue in the if statement for the word starting with "#"
    * 
    */
  public void loadWords(){
        try{
            Scanner file = new Scanner(new File(PUZZLE));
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
            System.out.println("Puzzle file was not found.");
        }
    }
    /*
    * This method randomly selects a given word from the loaded word txt file 
    * and it returns it as the puzzle answer
    */
    public String chooseWord(){
        ArrayList<String> difficultWords = new ArrayList<>();
        
         if(difficulty == 1){
            for(String word : words){
                if(word.length() <= 5){
                    difficultWords.add(word);
                }
            }
         } else if(difficulty == 2){
                for(String word : words){
                    if(word.length() > 5 && word.length() <= 8){
                        difficultWords.add(word);
                    }
                }
         } else{
            for(String word : words){
                if(word.length() >= 9){
                    difficultWords.add(word);
                }
            }
         }
         if(difficultWords.isEmpty()){
            return words.get(random.nextInt(words.size()));
         }
         int indexValue = random.nextInt(difficultWords.size());
         return difficultWords.get(indexValue);
    }
    /*
    * The scrambleWord() method randomly rearranges the letters of the selected word from the file 
    *and create a scrambled puzzle for the player to solve. 
    */
    public String scrambleWord(String word){
        char[] letters = word.toCharArray();
        for(int index = 0; index < letters.length; index++){
            int indexValue = random.nextInt(letters.length);

            char temporaryValue = letters[index];
            letters[index] = letters [indexValue];
            letters[indexValue] = temporaryValue;

        }
        return new String(letters);
    }
    /*
    * The guess method works to tell the player to essentially enter a guess and returns their response in uppercase lettering for the comparsion. 
    */
    public String getGuess(){
        System.out.println("Enter your guess: ");
        return input.nextLine().toUpperCase().trim();
    }
    /*
    * Validates the player's guessed word to see if it matches the correct word, returns
    true if the player has a correct guess and false if the words are not not matching.
    *
    *  
    */
    public boolean checkGuess(String guess, String answer){
        return guess.equals(answer);
    }
    
    /*
    * Prompts the player to choose a difficulty level for the word scramble puzzle.
    * This method basically has three difficulty choices : Easy, Medium, Hard.
    * Returns the selected difficulty level that the user chooses as an integer value.
    * If the player uses an option that is considered as invalid, the difficulty is defaulted to the Easy mode.
    *
    * 
    *  */
    public int chooseDifficultylevel(){
        System.out.println("Choose a difficulty level : ");
        System.out.println("1. Easy");
        System.out.println("2. Medium");
        System.out.println("3. Hard");
        
        int levelChoice = Integer.parseInt(input.nextLine());
        switch(levelChoice){
            case 1:
                return 1;
            case 2:
                return 2;
            case 3: 
                return 3;
            default:
                System.out.println("Invalid choice. Defaulting to the Easy Level.");
                return 1;
        }
    }
    /*
    * This method controls the entire game play of the Word Puzzle through loading words, 
    * selecting and scrambling a random word, running the player guesses 
    * and displaying the overall game results.
    */
    @Override
    public void playGame(){
        loadWords();
        String answer = chooseWord();

        
        String scrambledWord = scrambleWord(answer);
        //Modes for the user to choose from: Easy, Medium, Hard
        System.out.println("Welcome to the World Scramble Puzzle game");
        System.out.println("\n Unscramble this randomly chosen word: ");
        System.out.println(scrambledWord);
        
        int attempts;

        if(difficulty == 1){
            attempts = 5;
        } else if(difficulty == 2){
            attempts = 3;
        } else{
            attempts = 2;
        }
        while (attempts > 0){
            System.out.println("\n Attempts left over: " + attempts);
            String guess = getGuess();

            if(checkGuess(guess, answer)){
                System.out.println("Correct! You solved the puzzle, Great Job! :)");
                solved = true;
                return;
            } else{
                //Add a header for clearer formatting so it is more aesthetically pleasing
                System.out.println("Incorrect guess :<."); 
                attempts--;
            }
                
        }
        // Add an ending header to divide the game with the end of the players results and the correct word 
        System.out.println("\n Game Over!");
        System.out.println("The correct word was: " + answer); 
        currentPlayer.getStatistics().addLoss();
    }
    /* 
    * Returns the current solved portion of the puzzle.
    * 
    * Returns true if the player has finished the word puzzle in a correct formatting 
    * and false if the word scramble puzzle is not solved. 
    */
    public boolean isSolved(){
        return solved;
    }
}