import javax.management.RuntimeErrorException;

public class BinarySearchTree 
{
	private Node root;
	public BinarySearchTree()
	{
		root = null;
	}
	
	public void insert(int element)
	{
		Node newNode = new Node(element);
		//If tree is empty
		if(root == null)
		{
			root = newNode;
			System.out.println("Element "+element+" added as root node");
			return;
		}
		//Find parent of newNode
		Node parent = null;
		Node current = root;
		while(current != null)
		{
			if(element == current.key)
				return;
			parent = current;
			if(element < current.key)
				current = current.leftChild;
			else 
				current = current.rightChild;
		}
		//Making newNode left or right child of parent
		if(element < parent.key)
		{
			parent.leftChild = newNode;
		}
		else
		{
			parent.rightChild = newNode;
		}
	}
	public boolean search(int element)
	{
		if(root == null)
			throw new RuntimeException("Tree is empty!");
		
		Node current = root;
		while(current != null)
		{
			if(element == current.key)
				return true;
			if(element < current.key)
				current = current.leftChild;
			else
				current = current.rightChild;
		}
		return false;
	}
	
	public void delete(int key)
	{
		if(root==null)
		{
			System.out.println("Tree is emptry!");
			return;
		}
		Node current=root;
		Node parent=null;
		while(current!=null && key!=current.key)
		{
			parent=current;
			if(key<current.key)
				current=current.leftChild;
			else
				current=current.rightChild;
		}
		if(current==null)
		{
			System.out.println("Key not found!");
			return;
		}
		//Case 1: Current node is LEAF node
		if(current.leftChild==null && current.rightChild==null)
		{
			System.out.println("Current node "+key+" is leaf node");
			if(current==root) //If there is single node in tree
				root=null;
			else if(parent.leftChild==current)
				parent.leftChild=null;
			else
				parent.rightChild=null;
			return;
		}
		//Case 2: Current node has one CHILD
		if(current.leftChild==null ^ current.rightChild==null)
		{
			System.out.println("Current node "+key+" has one child");
			//finding child of current node
			Node child=null;
			if(current.leftChild==null)
				child=current.rightChild;
			else
				child=current.leftChild;
			
			//Making current's child to parent's child
			if(current==parent.leftChild)
				parent.leftChild=child;
			else
				parent.rightChild=child;
			return;
		}
		//Case 3: Current node has two CHILDS
		System.out.println("Current node "+key+" has two childs");
		Node successorParent=current;
		Node successor=current.rightChild;
		while(successor.leftChild!=null)
		{
			successorParent=successor;
			successor=successor.leftChild;
		}
		//System.out.println("Current node is "+current.key);
		//System.out.println("Inorder success of current node is "+successor.key);
		//System.out.println("Parent of inorder success "+successorParent.key);
		current.key=successor.key;
		
		if (successorParent.leftChild == successor) 
			successorParent.leftChild = successor.rightChild;
        else 
        	successorParent.rightChild = successor.rightChild;
	}
	
	public void inorder()
	{
		System.out.println("Inorder traversal");
		inorder(root);
		System.out.println();
	}
	private void inorder(Node node)
	{
		if(node == null)
			return;
		inorder(node.leftChild);
		System.out.print(node.key+" ");
		inorder(node.rightChild);
	}
	
	public void preorder()
	{
		System.out.println("Preorder traversal");
		preorder(root);
		System.out.println();
	}
	private void preorder(Node node)
	{
		if(node == null)
			return;
		System.out.print(node.key+" ");
		preorder(node.leftChild);
		preorder(node.rightChild);
	}
	
	public void postorder()
	{
		System.out.println("Postorder traversal");
		postorder(root);
		System.out.println();
	}
	private void postorder(Node node)
	{
		if(node == null)
			return;
		postorder(node.leftChild);
		postorder(node.rightChild);
		System.out.print(node.key+" ");
	}
	public int height()
	{
		return height(root);
	}
	private int height(Node node)
	{
		if(node == null)
			return -1;
		int leftHeight = height(node.leftChild);
		int rightHeight = height(node.rightChild);
		
		int h = Math.max(leftHeight, rightHeight) + 1;
		System.out.println("Height of "+node.key+" is "+h);
		return h;
	}
	public boolean isBalanced()
	{
		return isBalanced(root);
	}
	private boolean isBalanced(Node node)
	{
		// An empty tree is balanced
	    if(node == null)
	        return true;
		int lh = height(node.leftChild);
		int rh = height(node.rightChild);
		int f = Math.abs(lh - rh);
		
		// If height difference is more than 1, not balanced
		if(f >= 2)
			return false;
		
		// Recursively check left and right subtrees
		return isBalanced(node.leftChild) && isBalanced(node.rightChild);
	}
}
