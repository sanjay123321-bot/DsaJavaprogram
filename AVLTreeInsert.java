package treenew;
import java.util.*;
class Node9
{
    int key, height;
    Node9 left, right;
    Node9 (int value)
    {
        key = value;
        height = 1;
    } 
} 
class AVLTree{
    Node9 root;
    
    int height (Node9 ptr) 
    {
        if (ptr == null)
        return 0;
        return ptr.height;
    }

    int max (int a, int b) 
    {
        return (a > b) ? a : b;
    }
 
    Node9 rotateRight (Node9 b)
    {
        Node9 a = b.left;
        Node9 c = a.right;
        a.right = b;    
        b.left = c;
        b.height = max (height (b.left), height (b.right)) + 1;
        a.height = max (height (a.left), height (a.right)) + 1;
        return a;
    }
  
    Node9 rotateLeft (Node9 a) 
    {
        Node9 b = a.right;
        Node9 c = b.left;
        b.left = a;
        a.right = c;
        a.height = max (height (a.left), height (a.right)) + 1;
        b.height = max (height (b.left), height (b.right)) + 1;
        return b;
    }

    int getBalance (Node9 ptr) 
    {
        if (ptr == null)
        {
            return 0;
        }
        return height (ptr.left) - height (ptr.right);
    }
 
    Node9 insert (Node9 node, int key)
    {
        if (node == null)
            return (new Node9 (key));
    
        if (key < node.key)
            node.left = insert (node.left, key);
        else if (key > node.key)
            node.right = insert (node.right, key);
        else
            return node;
        node.height = 1 + max (height (node.left), height (node.right));
        int balance = getBalance (node);
    
        if (balance > 1 && key < node.left.key)
            return rotateRight (node);
        if (balance < -1 && key > node.right.key)
            return rotateLeft (node);   
        if (balance > 1 && key > node.left.key)
        {
            node.left = rotateLeft (node);
            return rotateRight (node);
        }
        
        if (balance < -1 && key < node.right.key)
        {
            node.right = rotateRight (node.right);
            return rotateLeft (node);
        }
        return node;
    }
 
    void preOrder (Node9 ptr) 
    {
        if (ptr != null)
        {
            System.out.print (ptr.key + " ");
            preOrder (ptr.left);
            preOrder (ptr.right);
        }
    }
}




public class AVLTreeInsert {
	public static void main (String[]args)
    {
        AVLTree tree = new AVLTree ();
        tree.root = tree.insert (tree.root, 10);
        tree.root = tree.insert (tree.root, 20);
        tree.root = tree.insert (tree.root, 30);
        tree.root = tree.insert (tree.root, 40);
        tree.root = tree.insert (tree.root, 50);
        tree.root = tree.insert (tree.root, 25);
        System.out.println ("Tree Traversal");
        tree.preOrder (tree.root);
    } 

}
