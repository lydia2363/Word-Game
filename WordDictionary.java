/**
 * Name: Lydia Girma
 * File: WordDictionary.java
 * 
 * Description: A sorting algorithm that is made without utilities used to showcase the word bank in alphabetical order without a sorter.
 * 
 * Inputs: Arrays of Strings that can be sorted
 * Outputs: The same arrays that are sorted in accordance to where they correspond in the alphabet
 */


/* Change Log:
# -----------------------------------------------------------
# 6 July 26 - Creation of Word Dictionary file - added private data field for LinkedList<String> and constructor
# 7 July 26 - Creation of Method stub for addWord(String word)
# 11 July 26 - Creaton of capacity/size for words in the list
*/
public class WordDictionary{

    private LinkedList<String> words;
    /**
     * Constructor that builds an instance of the WordDictionary object
     * Utilizes a Linked List that can hold dictionary words
     */
    public WordDictionary(){
        words = new LinkedList<String>();
    }
    //Adds a word to the new dictionary instance that is created
    // the parameter is the String word that is going to be added into the dictionary word list
    public void addWord(String word){
        //Calls the File Manager to read through the words inside of the Word List file and adds them in accordance to the Linked List data type <String> in the words data field.
        words.add(word);
    }
    // This method depicts the current size of the word list
    // The method returns the total capacity of the words held in the dictionary
    public int capacity(){
        return words.capacity();
    }
    /**
     * The getWord(int element) method locates a certain wrod that is from the dictionary that is based on the index position
     * The linked list goes from node to node to find the element that is needed, as it is traversed.
     * 
     * @param element the index position of the word that needed to be found 
     * @return the string element that is held at a certain index value
     */
    public String getWord(int element){
        Node<String> currentNode = words.getHead();
        for(int index = 0; index < element; index++){
            currentNode = currentNode.getNextNode();
        }
        return currentNode.getElement();
    }
}