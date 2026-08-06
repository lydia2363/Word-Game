/* Name: Lydia Girma
 * 
 * File: Node.java
 * 
 * Description: Utilizes a custom single linked list with a single node in which stores a single element and references the next nodes.
 * 
 * Inputs: An element of the generic of the type E passed through the constructor
 * Outputs: The outputs are not applicable
 * 
 * 
 */

/* Change Log:
# ---------------------------------------------------------------------------------------------------------------------------------------
# 8 July 26     Creation of Game Manager File, added private data types for the linked list class
# 11 July 26    Created the constructor that creates a new node and initializes the value of the nextNode 
# 23 July 26    Created the getters and setters to return the element and next Node
# 31 July 26    Wrote out detailed comments for the Node.java class for a clearer interpretation of what I implemented in my program
# ---------------------------------------------------------------------------------------------------------------------------------------
*/

public class Node <E>{
    // Custom node class for the linked list class
    private E element;
    //Holds the reference to the next node in the linked list
    //This permits the node to connect with other nodes and form a linked data structure.
    private Node<E> nextNode;
    
    //This is a constructor that creates a new node and utilizes the element value.
    // The nextNode is set to the value of null since the node cannot point to a separate node yet.
    public Node(E element){
        this.element = element;
        this.nextNode = null;
    }
    // Returns the element that is placed in the current node.
    // This permits other classes to have access to the data that is inside of the node.
    public E getElement(){
        return element;
    }
    //Returns the reference of the next node in the linked list that is being utilized
    // This permits the linked list to move from one node to the next node.
    public Node<E> getNextNode(){
        return nextNode;
    }
    //The nextNode is then updated and pushed to referenced to another node.
    // Primarily used when adding or removing nodes from a custom linked list.
    public void setNextNode(Node<E> nextNode){
        this.nextNode = nextNode;
    }
    // Sets a new element value that is in the current node.
    // Allows the data contained in the node to be updated after being created
    public void setElement(E element){
        this.element = element;
    }
}