public class TestTree 
{
	public static void main(String[] args) 
	{
		BinarySearchTree tree = new BinarySearchTree();
		
		tree.insert(60);
		tree.insert(30);
		tree.insert(120);
		tree.insert(90);
		tree.insert(100);
		tree.insert(150);
		
		System.out.println(tree.isBalanced());
	}
}
