package treenew;


import java.util.*;
//Representing a Node of a Binary tree
class Node8{
  int value;
  Node8 left,right;
  //constructor
  Node8(int value)
  {
      this.value=value;
      left=right=null;
  } 
}
class BreadthFirstSearch
{
    Node8 root;  //Root of the Binary tree
    BreadthFirstSearch()
   {
       root=null;
   }
    /*level order traversal of a binary tree */  
    public void levelOrder(Node8 ptr)    
    {
        if(ptr==null)
        return ;
        //Creating a Queue Object
        Queue queue=new LinkedList();
        queue.add(ptr);  //adding an element to queue
        while(!queue.isEmpty())
        {
            Node8 node=(Node8)queue.poll();  //removing an element from queue
            System.out.print(node.value+" ");
            if(node.left!=null)
            queue.add(node.left);  //adding an element to queue
            if(node.right!=null)
            queue.add(node.right); //adding an element to queue
        }
    }
}

public class BredthFirstsearchnode {
	public static void main(String[] args)
    {
        BreadthFirstSearch bst=new BreadthFirstSearch();
        //creating the nodes of binarytree
        bst.root=new Node8(50);
        bst.root.left=new Node8(30);
        bst.root.right=new Node8(70);
        bst.root.left.left=new Node8(10);
        bst.root.left.right=new Node8(40);
        bst.root.right.left=new Node8(60);
        bst.root.right.right=new Node8(90);
        bst.levelOrder(bst.root);
 }

}
