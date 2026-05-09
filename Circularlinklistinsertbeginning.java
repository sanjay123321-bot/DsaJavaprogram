package datastructure;

import java.lang.*;
public class Circularlinklistinsertbeginning {
    
    public class Node{
        int element;
        Node next;
        public Node(int element) {
            this.element = element;
        }
    }

    public Node head = null;
    public Node tail = null;
    int size=0;

    public void insertBegin(int element){
        Node newEle = new Node(element);
        if(head == null) {
            head = newEle;
            tail = newEle;
            newEle.next = head;
        }
        else {
            newEle.next=head;
            head=newEle;
            tail.next = head;
        }
        size++;
    }

    public void print() {  //print function
        Node current = head;
        if(head == null) {
            System.out.println("List is empty");
        }
        else {
            System.out.println("Nodes of the circular linked list: ");
            do{
                System.out.print(" "+ current.element);
                current = current.next;
            }while(current != head);
            System.out.println();
        }
    }
    public static void main(String[] args) {
    	Circularlinklistinsertbeginning Obj = new Circularlinklistinsertbeginning();
        Obj.insertBegin(11);
        Obj.insertBegin(22);
        Obj.insertBegin(33);
        Obj.insertBegin(44);
        Obj.insertBegin(55);

        Obj.print();
        Obj.insertBegin(66);
        Obj.print();
        
    }

    
}
