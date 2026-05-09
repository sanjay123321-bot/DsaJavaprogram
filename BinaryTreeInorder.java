package datastructurequeue;
class Node1
{
    Node1 left ,right;
    int value;
    Node1(int value) 
    {
        this.value=value;
        left=null;
        right=null;
    }
}
class Inorder
{
    Node1 root;  //root of the binary tree
    Inorder()
    {
        root=null;
    }
    /*inorder traversal of binary tree */
    public void inorder(Node1 ptr)
    {
        if(ptr==null)
        return ;
        /*first traverse left child */
        inorder(ptr.left);
        /*then print the value of node */
        System.out.print(ptr.value+" ");
        /* now traverse the right child */
        inorder(ptr.right);
    }
}

public class BinaryTreeInorder {
	public static void main(String[] args)
    {
        Inorder t=new Inorder();
        t.root=new Node1(1);
        t.root.left=new Node1(2);
        t.root.right=new Node1(3);
        t.root.left.left=new Node1(4);
        t.root.left.right=new Node1(5);
        t.root.right.left=new Node1(6);
        t.root.right.right=new Node1(7);
        System.out.println ("\nInorder traversal");
	    
        t.inorder(t.root);
    }

}
