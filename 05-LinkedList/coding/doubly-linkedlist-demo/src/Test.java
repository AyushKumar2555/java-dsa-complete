public class Test 
{
	public static void main(String[] args) 
	{
		LinkedList list = new LinkedList();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(40);
		list.add(50);
		list.printForward();
		System.out.println(list.removeLast());
		list.printForward();
		//list.printBackward();
		//System.out.println(list.search(30));
		//System.out.println(list.search(32));
		
	}
}
