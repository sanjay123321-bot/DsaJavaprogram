package datastructure;

import java.lang.*;

class DoublyLinkedList3
{
  Node head;
  // not using parameterized constructor would by default
  // force head instance to become null
  // Node head = null;  // can also do this, but not required

  // Node Class
  class Node
  {
    int data;
    Node next, prev;

      Node (int x)		// parameterized constructor
    {
      data = x;
      next = null;
      prev = null;
    }
  }

  public void insertBeginning (int data)
  {
    // Creating newNode memory & assigning data value
    Node freshNode = new Node (data);

    freshNode.next = head;
    freshNode.prev = null;

    // if DLL had already >=1 nodes
    if (head != null)
      head.prev = freshNode;

    // changing head to this
    head = freshNode;
  }


  // function for deleting first node
  public void deleteInitial ()
  {
    if (head == null)
      {
	System.out.println ("List is empty");
	return;
      }
    else
      {
	//testing for the presence of a single node in the list, If not, Then head and tail will be re-directed
	if (head != null)
	  {
	    head = head.next;
	  }
	//if only one node exist both head and tail will be redirected to null
	else
	  {
	    head = null;
	  }
      }
  }


  void printList ()
  {
    //Node current will point to head
    Node curr = head;
    if (head == null)
      {
	System.out.println ("List is empty");
	return;
      }
    while (curr != null)
      {
	//Prints each node by increasing order of the pointer
	System.out.print (curr.data + " ");
	curr = curr.next;
      }
    System.out.println ();
  }

}
public class Doublelinslistdeletebegining {
	 public static void main (String args[])
	  {
	    DoublyLinkedList3 doublylist = new DoublyLinkedList3 ();

	      doublylist.insertBeginning (3);
	      doublylist.insertBeginning (2);
	      doublylist.insertBeginning (1);
	      doublylist.insertBeginning (4);
	      doublylist.insertBeginning (7); 
	      doublylist.insertBeginning (17);

	      System.out.println ("List before deletion : ");
	      doublylist.printList ();

	      doublylist.deleteInitial ();
	      doublylist.deleteInitial ();
	      System.out.println ("List after deletion : ");
	      doublylist.printList ();
	     
	 
	      
	  }

}
