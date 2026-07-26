public class Test 
{
	public static void main(String[] args) 
	{
		LinkedList<Integer> list = new LinkedList<Integer>();
		list.add(90);
		list.add(50);
		list.add(123);
		list.add(6);
		list.add(300);
		//list.displayElements();
		System.out.println(list.search(50));
		System.out.println(list.search(134));
	}
}
