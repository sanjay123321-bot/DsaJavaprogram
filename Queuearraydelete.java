package datastructure;
import java.util.*;

class Queue1
{
  int front, rear, size;
  int capacity;
  int array[];

  public Queue1 (int capacity)
  {
    this.capacity = capacity;
    front = this.size = 0;
    rear = capacity - 1;
    array = new int[this.capacity];
  }

  // Queue is full when size becomes
  // equal to the capacity
  boolean isFull (Queue1 queue)
  {
    return (queue.size == queue.capacity);
  }

  // Queue is empty when size is 0
  boolean isEmpty (Queue1 queue)
  {
    return (queue.size == 0);
  }

  // Method to add an item to the queue.
  // It changes rear and size
  void enqueue (int item)
  {
    if (isFull (this))
      return;
    this.rear = (this.rear + 1) % this.capacity;
    this.array[this.rear] = item;
    this.size = this.size + 1;
    System.out.println (item + " enqueued to queue");
  }

  // Method to remove an item from queue.
  // It changes front and size
  int dequeue ()
  {
    if (isEmpty (this))
      return Integer.MIN_VALUE;

    int item = this.array[this.front];
    this.front = (this.front + 1) % this.capacity;
    this.size = this.size - 1;
    return item;
  }
  
  public void disp() 
  /* function to display the elements of the queue */ {
	    
		System.out.print("The elements in the queue are:");
		if(front == -1) {
			System.out.print("\nQueue is Empty");
		} 
                else {
			for(int i = front; i <= rear; i++) {
				System.out.print(array[i] + "  ");
			}
		}
		System.out.println();
	}

}

public class Queuearraydelete {
	public static void main (String[]args)
	  {
	    Queue1 queue = new Queue1 (100);

	      queue.enqueue (10);
	      queue.enqueue (20);
	      queue.enqueue (30);
	      queue.enqueue (40);
	      queue.disp();
	      System.out.println ();
	      
	      System.out.println (queue.dequeue () + " dequeued from queue");
	      System.out.println (queue.dequeue () + " dequeued from queue");
	      queue.disp();

	  }

}
