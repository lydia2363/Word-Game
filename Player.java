/* Name: Lydia Girma
* 
* File: Player.java
*
* Description: 
*  Player.java essentially represents a player in the game by holding the players informaiton like the player's name, 
*  score and statistics.
*
* This class is primarily used for the player information, utilizing the Statistics class to track wins, 
* losses and rounds of the word games played by the user.
*
* Inputs: 
* The player name that is specifically given through the constructor and score values increase or decrease based on game play performance.
*
* Outputs: The output is the returned player information that is the name, score and statistics.
*
*/

/* Date Description
# -----------------------------------------------------------
# 08 July 26 Creation of Player File
# 09 July 26 Wrote private data fields for the players information and built constructors and getters
# 26 July 26 Utilized the Player Class with the Statistics class to automatically update the players game performance
# 28 July 26 Added validation for the player name and setters and getters for score to prevent negative or invalid scores
# 31 July 26 Added the addScore() method to allow the program to update the player's points after the game is done
*/

public class Player{

    // Private Data fields for the player's information: name, score, wins and losses.
    private String name;
    private int score;
    private Statistics statistics;


    //Constructor for the Player class that takes in the player's name as a parameter and initializes the other data fields from the user input.
    public Player(String name){
        this.name = name;
        this.score = 0;
        this.statistics = new Statistics();
    }
    //Getters for the player's information: name, score, wins and losses.
    public String getName(){
        return name;
    }
    // This method updates the player's name while checking that the input is not null or empty
    // If the name that the user types in is invalid, the default name that the Player receives is "User".
    public void setName(String name){
        if(name != null && !name.trim().isEmpty()){
            this.name = name;
        } else{
            this.name = "User";
        }
    }
    //Getter that returns the current score of the player
    public int getScore(){
        return score;
    }
    //This method updates the player's score and prevents invalid score data, in specifics negative scores.
    // If a negative score is given, the score is defaulted to the value of 0. 
     public void setScore(int score){
        if(score >= 0){
            this.score = score;
        } else{
            this.score = 0;
        }
    }
    //This method adds the points to the player's current score through utilizing the setScore() method, primarily to keep the score validated.
    public void addScore(int points){
        setScore(score + points);
    }
    // This method returns the Statistics object that is relative to the player.
    // This is mainly allows the player's wins, losses, rounds played and win percentage to be retrieved.
    public Statistics getStatistics(){
        return statistics;
    }
   
    
    
}