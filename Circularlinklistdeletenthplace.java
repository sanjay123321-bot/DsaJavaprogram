package datastructure;
import java.util.*;

public class Circularlinklistdeletenthplace {
	 
	    public class Node{
	        int element;
	        Node next;

	        public Node(int element) {
	            this.element = element;
	        }
	    }
	    public Node head = null;
	    public Node tail = null;

	    public void print() {
	        Node temp = head;
	        if(head == null) {
	            System.out.println("null");
	        }
	        else {
	            do{
	                System.out.print(" "+ temp.element);
	                temp = temp.next;
	            }while(temp != head);
	            System.out.println();
	        }
	    }

	    public void add(int element){
	        Node newNode = new Node(element);
	        if(head == null) {
	            head = newNode;
	            tail = newNode;
	            newNode.next = head;
	        }
	        else {
	            tail.next = newNode;
	            tail = newNode;
	            tail.next = head;
	        }
	    }
	    // Function return number of nodes present in list
	    public int Length()
	    {
	        Node current = head;
	        int count = 0;
	        // if list is empty
	        // simply return length zero
	        if (head == null)
	        {
	            return 0;
	        }
	        // traverse forst to last node
	        else
	        {
	            do
	            {
	                current = current.next;
	                count++;
	            } while (current != head);
	        }
	        return count;
	    }

	    public int calcLen(){
	        int len = 0;
	        Node temp=head;

	        while(temp!=tail){
	            temp = temp.next;
	            len++;
	        }
	        return len;
	    }

	    public void deleteNthNode(int n)
	    {
	        int len = calcLen();

	        // Can only insert after 1st position
	        // Can't insert if position to insert is greater than size of Linked List
	        if(n < 1 || n >len)
	        {
	            System.out.println("Can't delete\n");

	        }
	        else
	        {
	            if(n == 1)
	            {
	                // head has to be deleted
	                System.out.println("Deleted: " + head.element);
	                head = head.next;
	                return;
	            }
	          	            
	            // required to traverse
	            Node temp = head;
	            Node previous = null;

	            // traverse to the nth node
	            while(--n > 0) {
	                previous = temp;
	                temp = temp.next;
	            }
	            // assigned next node of the previous node to nth node's next
	            previous.next = temp.next;
	            System.out.println("Deleted: " + temp.element);
	        }
	    }
	    public static void main(String[] args) {
			 Circularlinklistdeletenthplace Obj = new Circularlinklistdeletenthplace();
		        Obj.add(10);
		        Obj.add(20);
		        Obj.add(30);
		        Obj.add(40);
		        System.out.println("List Before Deletion");
		        Obj.print();
		        Obj.deleteNthNode(2);
		        System.out.println("List After Deletion");
		        Obj.print();
		    }
	}