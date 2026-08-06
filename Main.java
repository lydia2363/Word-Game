/* Name: Lydia Girma
 * 
 * File: Main.java
 * Description: Prompts the end user for the player's name, displays the main menu options, and shows the chosen game mode
 * 
 * Inputs: Player name and menu selection through the terminal
 * Outputs: The console menu text
 * 
 * 
 */


/* Change Log:
# -----------------------------------------------------------
# 03 July 26 Creation – Main class stub 
# 08 July 26 Wrote the in menu options
# 11 July 26 Added switch statements to pass through the users choices
# 12 July 26 Wrote a while statement that validates the name the user inputs into the terminal
# 27 July 26 Wrote a while loop that checks the user or player's name input
# 27 July 26 Added a game loop that allows the player to continue playing until they choose to exit the game
# 27 July 26 Included player wins being tracked and exit message after games are completed
*/

import java.util.Scanner;

public class Main{
    
    /**
     * The main method is the testing file for the Word Games application
     * The user data is sest up, the menu catalog is organized to allow the user to select different games efficiently
     * The different games include Crossword Search, Wordle and Word Puzzle
     * 
     * The main file logs the player statistics and scoring, and handles the application exit menu and final leaderboard results
     * 
     * 
     * @param args This is the argument that is passed through the main method in the Word Games application
     */
    public static void main(String[] args){
    // Custom class that runs the games, creates the objects of the games, and calls the methods of the games to run them. 
    Scanner userInput = new Scanner(System.in);
    //Introduction to Word games
    System.out.println(" Welcome to Word Games :)");
    // Ending header for file
    System.out.println("-----------------------------------------------------");

    String name;

    while(true){
        System.out.println("Enter your name: ");
        name = userInput.nextLine();

        if(name.trim().length() > 1){
            name = name.trim();
            break;
        }
        System.out.println("Your name is invalid. Please enter a name that is not an empty string, contains only spaces, a single letter, or a single letter with spaces..");
        }
        Player currentPlayer = new Player(name);
        
    boolean playGame = true;
    while(playGame){
        System.out.println("The name you entered is valid. You may proceed with selecting the word game");
    
        System.out.println("-------------------------------");
        System.out.println("1. Crossword Search");
        System.out.println("2. Wordle");
        System.out.println("3. Word Puzzle");
        System.out.println("4. Exit");
        System.out.println("Enter your choice (1 - 4): ");
    
         int choice = Integer.parseInt(userInput.nextLine());

    switch(choice){
        case 1:
        System.out.println("Choose Difficulty: ");
        System.out.println("1. EASY");
        System.out.println("2. Medium");
        System.out.println("3. HARD");

        int level = Integer.parseInt(userInput.nextLine());
        CrosswordsearchGame wordSearch;

        
        if(level == 1){
            wordSearch = new CrosswordsearchGame(8, 8,1);
           //This loads words from the wordSearchWords.txt file
            wordSearch.loadWords();
            wordSearch.chooseWords(5);
        } else if(level == 2){
            wordSearch = new CrosswordsearchGame(10, 10,2);
            //This loads words from the wordSearchWords.txt file
            wordSearch.loadWords();
            wordSearch.chooseWords(8);
        } else {
            wordSearch = new CrosswordsearchGame(12, 12,3);
            //This loads words from the wordSearchWords.txt file
            wordSearch.loadWords();
            wordSearch.chooseWords(12);
        }
    
    // Checks how many words are in the current game (strictly for testing purposes)
    wordSearch.showSelectedWords();
    //Places words Only One time
    wordSearch.placeAllWords();
    //Adds a round played to the players statistics 
    currentPlayer.getStatistics().addRound();
    //Functionality of the game allows the user to interact with the Cross word game
    wordSearch.playGame(name);
    //Updates player score after game is finished
    if(wordSearch.allWordsFound()){
        currentPlayer.getStatistics().addWin();
    }
    currentPlayer.addScore(wordSearch.getScore());

    FileManager.writeWordsToFile("leaderboard.txt", currentPlayer.getName(), currentPlayer.getScore(), level);
    // Include the new dictionary used for the crossword search based on the file
    // Create a playGame() method in CrosswordSearchGame
    GameManager manageGame = new GameManager(currentPlayer, userInput);
    int nextDecision = manageGame.endGame(currentPlayer);
    
    
    if(nextDecision == 4){
    System.out.println("Thanks for playing, " + currentPlayer.getName() + "!");
    playGame = false;
    }
    break;
        case 2:
            // Build a WordleGame and start the game
            WordDictionary dictionary = new WordDictionary();
            FileManager.readWordsInFile(Constants.WORD_FILE, dictionary);
            RandomWordGenerator generateWord = new RandomWordGenerator();
            String word = generateWord.getRandomWord(dictionary);
            WordleGame wordle = new WordleGame(word, userInput);
            //Adds a round to the players statistics
            currentPlayer.getStatistics().addRound();
            wordle.playGame();

            if(wordle.isGameWon()){
                currentPlayer.getStatistics().addWin();
                currentPlayer.addScore(100);

            } else{
                currentPlayer.getStatistics().addLoss();
            }
            GameManager wordleGame = new GameManager(currentPlayer, userInput);
            int wordleChoice = wordleGame.endGame(currentPlayer);
            if(wordleChoice == 4){
                System.out.println("Thanks for playing, " + currentPlayer.getName() + "!");
                playGame = false;
            }
            
            break;
        case 3:
            // Creates and starts the Word Puzzle game
            WordPuzzle temporaryPuzzle = new WordPuzzle(1, currentPlayer);
            
            int difficulty = temporaryPuzzle.chooseDifficultylevel();
            
            currentPlayer.getStatistics().addRound();
            WordPuzzle wordPuzzle = new WordPuzzle(difficulty, currentPlayer);

            wordPuzzle.playGame();
            currentPlayer.getStatistics().addRound();
            if(wordPuzzle.isSolved()){
                currentPlayer.getStatistics().addWin();
                currentPlayer.addScore(100);
            } else{
                currentPlayer.getStatistics().addLoss();
            }
            GameManager puzzleGame = new GameManager(currentPlayer, userInput);
            int puzzleChoice = puzzleGame.endGame(currentPlayer);
            if(puzzleChoice == 4){
                System.out.println("Thanks for playing, " + currentPlayer.getName() + "!");
                break;
            }
        case 4:
        // Exits the Word Games application when the player chooses the Exit (4) option
        System.out.println("Final Leaderboard Stats:");
        ScoreBoard board = new ScoreBoard();
        board.addPlayer(currentPlayer);
        board.showScores();
        //Clears leaderboard after final results for player are revealed
        FileManager.clearLeaderboard();
        System.out.println("Thanks for playing. Goodbye. " + currentPlayer.getName() + "!");
            
        playGame = false;
        break;
        default:
            System.out.println("Invalid option. Please enter a number between 1 and 4.");
            break;
    }
    }
    // Closes the scanner before the program ends
    userInput.close();
}
}









