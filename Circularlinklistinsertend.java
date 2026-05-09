package datastructure;
import java.lang.*;

public class Circularlinklistinsertend {
	
public class Node
{
    int element;
    Node next;
    public Node(int element)
    {
        this.element = element;
    }
}

public Node head = null;
public Node tail = null;
int size=0;

public void insertEnd(int element){
    Node newEle = new Node(element);
    if(head == null) {
        head = newEle;
        tail = newEle;
        newEle.next = head;
    }
    else {
        tail.next=newEle;
        newEle.next=head;
        tail=newEle;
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
	Circularlinklistinsertend Obj = new Circularlinklistinsertend();
Obj.insertEnd(11);
Obj.insertEnd(22);
Obj.insertEnd(33);
Obj.insertEnd(44);

Obj.print();
Obj.insertEnd(56);
Obj.print();
}
}