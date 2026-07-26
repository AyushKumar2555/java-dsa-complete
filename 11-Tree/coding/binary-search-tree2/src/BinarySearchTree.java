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
			System.out.println("Element "+element+" added as left child of "+parent.key);
			parent.leftChild = newNode;
		}
		else
		{
			System.out.println("Element "+element+" added as right child of "+parent.key);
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
}
