package treenew;
import java.util.LinkedList;
import java.util.Queue;
class TreeNode {
	  public int value;
	  public TreeNode left;
	  public TreeNode right;
	 
	  public TreeNode(int value) {
	    this.value = value;
	    right = null;
	    left = null;
	  }
	}
class TreeMock {
	  public static TreeNode createBfsMock() {
	    TreeNode rootTreeNode = new TreeNode(1);
	    TreeNode treeNode2 = new TreeNode(2);
	    TreeNode treeNode3 = new TreeNode(3);
	    TreeNode treeNode4 = new TreeNode(4);
	    TreeNode treeNode5 = new TreeNode(5);
	    TreeNode treeNode6 = new TreeNode(6);
	    TreeNode treeNode7 = new TreeNode(7);
	    TreeNode treeNode8 = new TreeNode(8);
	 
	    rootTreeNode.left = treeNode2;
	    rootTreeNode.right = treeNode3;
	 
	    treeNode2.left = treeNode4;
	    treeNode2.right = treeNode5;
	    treeNode3.right = treeNode6;
	 
	    treeNode5.left = treeNode7;
	    treeNode5.right = treeNode8;
	 
	    return rootTreeNode;
	  }
	}


public class Breadthfirstsearchtree {
	public static void main(String[] args) {
	    bfsForTree(TreeMock.createBfsMock());
	  }
	 
	  public static void bfsForTree(TreeNode node) {
	    Queue<TreeNode> queue = new LinkedList<>();
	    queue.add(node);
	 
	    while (!queue.isEmpty()) {
	     TreeNode currentNode = queue.poll();
	 
	      if (currentNode != null) {
	        System.out.print(currentNode.value + " ");
	        queue.add(currentNode.left);
	        queue.add(currentNode.right);
	      }
	    }
	  }

}
