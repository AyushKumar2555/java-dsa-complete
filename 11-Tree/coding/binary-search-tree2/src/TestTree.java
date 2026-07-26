public class TestTree 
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
		
		System.out.println(tree.search(60));
		System.out.println(tree.search(10));
		System.out.println(tree.search(90));
		System.out.println(tree.search(150));
	}
}
