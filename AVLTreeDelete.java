package treenew;
class Node10
{
  int key, height;
  Node10 left, right;

    Node10 (int d)
  {
    key = d;
    height = 1;
  }
}

class AVLTree1
{
  Node10 root;

  int height (Node10 N)
  {
    if (N == null)
      return 0;
    return N.height;
  }

  Node10 rotateRight (Node10 b)
  {
    Node10 a = b.left;
    Node10 c = a.right;

    a.right = b;
    b.left = c;

    b.height = Math.max (height (b.left), height (b.right)) + 1;
    a.height = Math.max (height (a.left), height (a.right)) + 1;

    return a;
  }

  Node10 rotateLeft (Node10 a)
  {
    Node10 b = a.right;
    Node10 c = b.left;

    b.left = a;
    a.right = c;

    a.height = Math.max (height (a.left), height (a.right)) + 1;
    b.height = Math.max (height (b.left), height (b.right)) + 1;

    return b;
  }

  int getBalance (Node10 N)
  {
    if (N == null)
      return 0;
    return height (N.left) - height (N.right);
  }

  Node10 insert (Node10 node, int key)
  {
    if (node == null)
      return (new Node10 (key));

    if (key < node.key)
      node.left = insert (node.left, key);
    else if (key > node.key)
      node.right = insert (node.right, key);
    else
      return node;

    node.height = 1 + Math.max (height (node.left), height (node.right));

    int balance = getBalance (node);
    if (balance > 1 && key < node.left.key)
      return rotateRight (node);

    if (balance < -1 && key > node.right.key)
      return rotateLeft (node);

    if (balance > 1 && key > node.left.key)
      {
	node.left = rotateLeft (node.left);
	return rotateRight (node);
      }

    if (balance < -1 && key < node.right.key)
      {
	node.right = rotateRight (node.right);
	return rotateLeft (node);
      }

    return node;
  }

  Node10 minValueNode (Node10 node)
  {
    Node10 temp;
    for (temp = node; temp.left != null; temp = temp.left);

    return temp;
  }

  Node10 deleteNode (Node10 root, int key)
  {
    if (root == null)
      return root;

    if (key < root.key)
      root.left = deleteNode (root.left, key);

    else if (key > root.key)
      root.right = deleteNode (root.right, key);

    else
      {

	if ((root.left == null) || (root.right == null))
	  {
	    Node10 temp = null;
	    if (temp == root.left)
	      temp = root.right;
	    else
	      temp = root.left;

	    if (temp == null)
	      {
		temp = root;
		root = null;
	      }
	    else
	      root = temp;
	  }
	else
	  {

	    Node10 temp = minValueNode (root.right);

	    root.key = temp.key;

	    root.right = deleteNode (root.right, temp.key);
	  }
      }

    if (root == null)
      return root;

    root.height = Math.max (height (root.left), height (root.right)) + 1;
    int balance = getBalance (root);

    if (balance > 1 && getBalance (root.left) >= 0)
      return rotateRight (root);

    if (balance > 1 && getBalance (root.left) < 0)
      {
	root.left = rotateLeft (root.left);
	return rotateRight (root);
      }

    if (balance < -1 && getBalance (root.right) <= 0)
      return rotateLeft (root);

    if (balance < -1 && getBalance (root.right) > 0)
      {
	root.right = rotateRight (root.right);
	return rotateLeft (root);
      }

    return root;
  }

  void preOrder (Node10 node)
  {
    if (node != null)
      {
	System.out.print (node.key + " ");
	preOrder (node.left);
	preOrder (node.right);
      }
  }
}


public class AVLTreeDelete {
	public static void main (String[]args)
	  {
	    AVLTree1 tree = new AVLTree1 ();
	      tree.root = tree.insert (tree.root, 3);
	      tree.root = tree.insert (tree.root, 1);
	      tree.root = tree.insert (tree.root, 5);
	      tree.root = tree.insert (tree.root, 0);
	      tree.root = tree.insert (tree.root, 2);
	      tree.root = tree.insert (tree.root, 4);
	      tree.root = tree.insert (tree.root, 6);
	      System.out.println ("Preorder traversal is : ");
	      tree.preOrder (tree.root);
	      tree.root = tree.deleteNode (tree.root, 6);
	      tree.root = tree.deleteNode (tree.root, 5);
	     // tree.root = tree.deleteNode (tree.root, 4);
	      System.out.println ("");
	      System.out.println ("Preorder traversal after " +
				  "deletion of [6,5,4] :");
	      tree.preOrder (tree.root);
	  }

}
