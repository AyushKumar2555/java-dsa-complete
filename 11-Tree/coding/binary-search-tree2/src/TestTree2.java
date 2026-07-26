public class TestTree2 
{
	public static void main(String[] args) 
	{
		BinarySearchTree tree = new BinarySearchTree();
		
		tree.insert(90);
		tree.insert(40);
		tree.insert(120);
		tree.insert(60);
		tree.insert(20);
		tree.insert(100);
		tree.insert(150);
		tree.insert(20);
		
		tree.inorder();
		tree.preorder();
	}
}
