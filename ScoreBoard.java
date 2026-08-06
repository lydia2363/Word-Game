/* Name: Lydia Girma
 * 
 * File: ScoreBoard.java
 * Description: The ScoreBoard.java file displays the player scores through utilizing a linked list.
 * The ScoreBoard.java file stores the objects of Player and shows their names and current scores.
 * 
 * Inputs: Player name and menu selection through the terminal
 * Outputs: The console menu text
 * 
 * 
 */

/* Change Log:
# -----------------------------------------------------------
# 03 July 26        Creation of ScoreBoard.java class structure to format and display the player scores
# 08 July 26        Added methods to read player score information from leaderboard.txt file
# 12 July 26        Added score displaying implementation to show final results of player when the game is exited.
# 27 July 26        Updated the ScoreBoard.java file to work alongside FileManager and contain player score information
# 31 July 26        Added leaderboard functionality to showcase the highest scores of the player first
*/


public class ScoreBoard{
//Custom class that can be used for the scoreboard of the game, like keeping track of the scores of the players, displaying the scores, and updating the scores. 

//Private data field that utilizes a custom linked list 
private LinkedList<Player> players;

// Default constructor for the Scoreboard class 
public ScoreBoard(){
    players = new LinkedList<Player>();
}
/**
 * Adds a player to the scoreboard status
 * @param the player added in the class
 */

public void addPlayer(Player player){
    players.add(player);
}
// Prints the players names scores based on the specified order they were added
public void showScores(){
    Node <Player> current = players.getHead();
    while(current != null){
        Player player = current.getElement();
        System.out.println(player.getName() + ":" + player.getScore());
        current = current.getNextNode();
    }
}
}