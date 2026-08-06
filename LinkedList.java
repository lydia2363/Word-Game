/* Name: Lydia Girma
 * 
 * File: LinkedList.java
 * Description: This file implements a custom linked list that is used directly to store the word bank for the games and scoreboard that does not use the collections java utilities.
 * 
 * Inputs: The Elements of type T that are added through the public void add() method
 * Outputs: Not applicable.
 * 
 * 
 */


/* Change Log:
# -----------------------------------------------------------
# 3 July 26 – Creation of Linked List File - wrote class name and method stubs with generic Node<T> including element and nextNode fields
#
# 5 July 26 - Added private data fields for the linked list, head and capacity
#
# 8 July 26 - Added LinkedList constructor to set the default values of the private data fields, head = null and capacity = 0
# 
# 11 July 26 - Added the Getter method for the Node<T> head data field so the list can be traversed
# 31 July 26 - Added descriptive comments to explain how the custom linked list stores the word bank for the games and scoreboard without using the java utilities.
*/


public class LinkedList<T>{
    //Custom linked list
    private Node<T> head;
    private int capacity;

    //Constructor sets an empty linked list.
    // The head is held to the value of null since there are no nodes present when the list is created.
    // Capacity is initially set to zero because the list does not hold any elements.
    public LinkedList(){
        head = null;
        capacity = 0;
    }
    // Adds a new element to the end of the the linked list and creates a new node that holds the stored data.
    //If the list is deemed as empty, the new node is placed as the head.
    // In other cirumstances, the method travels through the list until it is at the last node and connects to the newer node at the end of the linked list.
    public void add(T data){
        // Builds a nw node that holds the data elements
        Node<T> newerNode = new Node<T>(data);
        //Checks if the linked list is deemed as empty
        // If there are no head nodes present, the new nodes becomes the first node.
        if(head == null){
            head = newerNode;
        }
        else{
            //Starts the head node that moves through the linked list area
            Node<T> currentNode = head;
            //This moves the head node until the last node is reached
            while(currentNode.getNextNode() != null){
                currentNode = currentNode.getNextNode();

            }
            //Connects the last node to the node that is the newest created node.
            currentNode.setNextNode(newerNode);
        }
        //Increments the capacity count after adding a new node 
        capacity++;
    }
    //Returns the number of elements that are held inside of the linked list.
    public int capacity(){
        return capacity;
    }

    // Returns the first node so the list can be called by itself
    // This permits other classes to traverse and access the linked list from the start of it.
    public Node<T> getHead(){
        return head;
    }
   
}