package datastructure;
import java.lang.*;

class DoublyLinkedList4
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


    // function for deleting last node
    public void deleteLast ()
    {
        if (head == null)
        {
            return;
        }
        else
        {
            if (head != null)
            {
                Node temp = head;

                while (temp.next != null)
                    temp = temp.next;
                temp = temp.prev;
                temp.next = null;

            }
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


public class Doublelinklistdeleteend {
	public static void main (String args[])
    {
        DoublyLinkedList4 doublylist = new DoublyLinkedList4 ();

        doublylist.insertBeginning (3);
        doublylist.insertBeginning (2);
        doublylist.insertBeginning (1);
        doublylist.insertBeginning (4);
        doublylist.insertBeginning (7);

        System.out.println ("List before deletion : ");
        doublylist.printList ();



        doublylist.deleteLast ();
        doublylist.deleteLast ();
        System.out.println ("List after deleting last node : ");
        doublylist.printList ();



    }

}
