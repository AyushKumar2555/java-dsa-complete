public class Test2 
{
	public static void main(String[] args) 
	{
		LinkedList<String> list = new LinkedList<String>();
		list.add("Rakesh");
		list.add("Manoj");
		list.add("Imran");
		list.add("Ravi");
		list.add("Suman");
		//list.displayElements();
		System.out.println(list.search("Rehan"));
		System.out.println(list.search("Manoj"));
	}
}
