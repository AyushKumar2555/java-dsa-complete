public class Test 
{
	public static void main(String[] args) 
	{
		LinkedList list = new LinkedList();
		list.add(90);
		list.add(10);
		list.add(50);
		list.add(120);
		list.add(30);
		list.printElements();
		list.add(2,145);
		list.printElements();
	}
}
