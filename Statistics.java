/**
 * Name: Lydia Girma
 * 
 * File: Statistics.java
 * 
 * Description: This file tracks the statistics of the player based on the played rounds of each game. 
 * 
 * Inputs: NONE
 * Outputs: NONE
 * 
 * 
 * 
 */

/* Change Log:
# -----------------------------------------------------------
# 9 July 26     Creation of Statistics File - added private data fields: wins, losses, and roundsPlayed, constructors, getters and setters
# 22 July 26    Implemented methods to update statistics after each game is completed, including adding rounds, wins and losses.
# 26 July 26    Shared the Statistics functionality with the Player class to track the game automatically through the Player Class.
# 28 July 26    Added comments for description and to provide extra knowledge about the purpose of the Statistics class.
*/
public class Statistics{
    //Custom class for the Statistics of the game
    // Private data fields that store: the number of wins, losses and the number of rounds played.
    private int wins;
    private int losses;
    private int roundsPlayed;

    // Default constructor that stores the default values for wins, losses and RoundsPlayed
    public Statistics(){
        wins = 0;
        losses = 0;
        roundsPlayed = 0;
    }
    // This method returns the total number of games the player has won
    public int getWins(){
        return wins;
    }
    //This method returns the total number of games the player has lost
    public int getLosses(){
        return losses;
    }
    // //This method returns the total number of games the player has finished
    public int getroundsPlayed(){
        return roundsPlayed;
    }
    //Increments the player's win count by one after completing a game successfully.
   public void addWin(){
    wins++;
   }
   //Increments the player's loss count after a game has not been won. 
   public void addLoss(){
    losses++;
   }
   // Increments the total number of rounds played after each game is completed
   public void addRound(){
    roundsPlayed++;
}
//Updates the win count of the player with a safety check to avoid negative values
public void setWins(int wins){
    if(wins >= 0){
        this.wins = wins;
    } else{
        this.wins = 0;
    }
}
// Updates the losses count of the player with a safety check to avoid negative values.
public void setLosses(int losses){
    if(losses >= 0){
        this.losses = losses;
    } else{
        this.losses = 0;
    }
}
// Updates the players playd rounds with a saftey check to avoid negative values
public void setRoundsPlayed(int roundsPlayed){
    if(roundsPlayed >= 0){
        this.roundsPlayed = roundsPlayed;
    } else {
        this.roundsPlayed = 0;
    }
}

// Calculates and returns the percentage of games the player has won
// Returns the value of 0 if there are no rounds that are finished to prevent division by 0
public double getWinPercentage(){
    if(roundsPlayed == 0){
        return 0;
    }
    return ((double) wins/ roundsPlayed) * 100;
}
}
