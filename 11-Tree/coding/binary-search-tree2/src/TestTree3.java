public class TestTree3 
{
	public static void main(String[] args) 
	{
		BinarySearchTree tree = new BinarySearchTree();
		
		tree.insert(10);
		tree.insert(20);
		tree.insert(40);
		tree.insert(70);
		tree.insert(100);
		tree.insert(150);
		tree.insert(200);
		tree.insert(300);
		
		tree.inorder();
		tree.preorder();
	}
}
