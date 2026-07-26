public class Test 
{
	public static void main(String[] args) 
	{
		LinkedList list = new LinkedList();
		//System.out.println(list.isEmpty());
		list.add(80);
		//System.out.println(list.isEmpty());
		list.add(20);
		list.add(120);
		list.add(45);
		list.add(4);
		//list.showElements();
		System.out.println(list.search(9));
		System.out.println(list.search(20));
		System.out.println(list.search(80));
		System.out.println(list.search(4));
	}
}
