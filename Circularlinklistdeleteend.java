package datastructure;
import java.util.*;

public class Circularlinklistdeleteend {
	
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
    public void deleteLast() {
        if(head == null) {
            return;
        }
        else {
            if(head != tail ) {
                Node current = head;
                while(current.next != tail) {
                    current = current.next;
                }
                tail = current;
                tail.next = head;
            }
            else {
                head = tail = null;
            }
        }
    }
    public static void main(String[] args) {
		Circularlinklistdeleteend Obj = new Circularlinklistdeleteend();
        Obj.add(10);
        Obj.add(20);
        Obj.add(30);
        Obj.add(40);
        System.out.println("List Before Deletion");
        Obj.print();
        Obj.deleteLast();
        System.out.println("List After Deletion");
        Obj.print();
    }
}


