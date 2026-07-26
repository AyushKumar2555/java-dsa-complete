public class Test3 
{
	public static void main(String[] args) 
	{
		LinkedList<Object> list = new LinkedList<Object>();
		list.add("Rakesh");
		list.add(90);
		list.add("Imran");
		list.add(true);
		list.add(89.6);
		//list.displayElements();
		System.out.println(list.search("Rehan"));
		System.out.println(list.search("Manoj"));
	}
}
