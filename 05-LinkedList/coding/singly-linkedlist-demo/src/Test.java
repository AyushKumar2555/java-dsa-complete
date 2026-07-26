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
		list.displayElements();
		System.out.println(list.remove(90));
		list.displayElements();
		
	}
}
