/* Name: Lydia Girma
 * 
 * File: GameManager.java
 * Description: Maintains the ending and starting games by tracking the user who is currently playing, this implements the beginning and ending of the word games through displaying the current player, displaying player results to the terminal from each round and allowing the user to change their name and select another game or leave the game.
 * 
 * Inputs: 
 *    The Player Object in the GameManager file that is located in the constructor
 *    Menu catalog selections for the Game Over output
 *    Shows player information with the Scanner input updating the new player name
 * 
 * Outputs:
 *    Shows the player score, rounds played, wins, losses and win percentage after each game is completed
 *    Returns the users choice for continuing a different game after the completion of one game or exiting the Word game entirely
 * 
 */



/* Change Log
# -----------------------------------------------------------
# 5 July 26 Creation of Game Manager File - added private data field of Player currentUser, constructor
# 23 July 26 Updated GameManager to share data from the Player class and take the player's information during the game
# 24 July 26 Added endGame() to showcase player results including score, rounds played, wins, losses and win percentage.
# 25 July 26 Added menu catalog after each game is determined as over to allow players to select another game or exit the word game application
# 25 July 26 Included input functionality for the users to change their name after completing a game round.

*/
import java.util.Scanner; 

public class GameManager{
   //Custom class to manage the game like starting the game, ending the game, keeping track of the players and their scores, etcera. 
   private Player currentUser;
   private Scanner input;
   
   // This is a default constructor for the Game Manager class that utilizes the current Player and scanner Object used to collect the user input during the game
   public GameManager(Player currentUser, Scanner input){
      this.currentUser = currentUser;
      this.input = input;
   }

   /*
   * The method endGame(Player player) ends the current game and shows the final results of the player.
   *
   * The player's name, score, rounds played, wins, losses and win percentage are displayed. 
   * 
   * It also provides the user with the choice to update their name with a different name before showing the menu 
   * for the different game selection or exiting the program. 
   * 
   * Returns the menu selection that the user decides as an integer value.
   
   */
   public int endGame(Player player){
      System.out.println("----------- Game Over ----------");
      System.out.println("Game Results: ");
      System.out.println("Player: " + currentUser.getName());
      System.out.println("Score: " + currentUser.getScore());
      System.out.println("Round: " + currentUser.getStatistics().getroundsPlayed());
      System.out.println("\nRounds Played: " +  currentUser.getStatistics().getroundsPlayed());
      System.out.println("Wins: " + currentUser.getStatistics().getWins());
      System.out.println("Losses: " + currentUser.getStatistics().getLosses());
      System.out.println("Win percentage:" + String.format("%.2f", currentUser.getStatistics().getWinPercentage()) + "%");
      //Checks if the player would want to change their name for the new game rounds
      System.out.println("Would you like to change your name?");
      System.out.println("1. Yes");
      System.out.println("2. No");
      System.out.println("Enter a choice (1 - 2) :");

      int playerChoice = Integer.parseInt(input.nextLine());
      if( playerChoice == 1){
         System.out.println("Enter your new name, player:");
         String newPlayerName = input.nextLine();
         currentUser.setName(newPlayerName);
         System.out.println("Player name is updated! Hello, " + currentUser.getName() + "!");
         
      }
      // Prompts the user if they would like to play a different game or exit the application
      System.out.println("\nWould you like to play a different game or exit? Choose (1 - 4) : ");
      System.out.println("1. Play Word Search");
      System.out.println("2. Play Wordle");
      System.out.println("3. Play a word puzzle");
      System.out.println("4. Exit.");

      System.out.println("Enter Choice: ");

      int choice = Integer.parseInt(input.nextLine());
      return choice;
   }

  

}