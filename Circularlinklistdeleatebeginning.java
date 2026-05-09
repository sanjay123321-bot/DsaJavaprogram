package datastructure;
import java.lang.*;

public class Circularlinklistdeleatebeginning {
	
		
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
public void deleteFirst() {  
    if(head == null) {  
        return;  
    }  
    else {  
        if(head != tail ) {  
            head = head.next;  
            tail.next = head;  
        }  
        else {  
            head = tail = null;  
        }  
    }  
}  
public static void main(String[] args) {  
Circularlinklistdeleatebeginning Obj = new Circularlinklistdeleatebeginning();  
Obj.add(10); 
Obj.add(20);  
Obj.add(30);
Obj.add(40); 
System.out.println("List Before Deletion");  
Obj.print();
Obj.deleteFirst();
System.out.println("List After Deletion");
Obj.print();
} 
}