/* Name: Lydia Girma
 * 
 * Project: RandomWordGeneration.java
 * Description: Selects a random word from the WordDictionary to use in various levels for the games.
 * Inputs: The instance of WordDictionary
 * Outputs: A selected word by the random utility 
 * 
 * 
 */

/* Date Description
# -----------------------------------------------------------
#  7 July 26 - added the private data field for random and the RandomWordGenerator Constructor
#  9 July 26 - Added getRandomWord() method stub 
#  12 July 26 - Implemented planned constructor and method for selecting the random word.
*/
import java.util.Random;

public class RandomWordGenerator{
    /*
    * Selects a random word from a WordDictionary for use in any game mode
    *
    *  */
    private Random random;
    // Custom class that generates random words from lists of words that are stored in text files, like reading the words from the file, generating a random word from the list, and returning the random word. 
    
    // Constructor that generates with a new Random source for words
    public RandomWordGenerator(){
        random = new Random();
    }

    // This method particularly picks a random word from the dictionary and returns the randomly chosen word
    // The @param used in this method is dictionary from the WordDictionary that is picked 
    public String getRandomWord(WordDictionary dictionary){
        int indexValue = random.nextInt(dictionary.capacity());
        return dictionary.getWord(indexValue);
        // Randomly generate a index that is between 0 and dictionary.size() subtracted by one, 
        // The dictionary must use a linked list whether it is getHead() or getNext() to the specified index and returns the necessary word that is stored in that portion 
       
    }
    

}
