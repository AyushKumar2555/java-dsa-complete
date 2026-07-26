public class Test 
{
	public static void main(String[] args) 
	{
		Graph graph = new Graph();
		
		graph.addFriend("Amit", "Manoj");
		graph.addFriend("Amit", "Rakesh");
		graph.addFriend("Manoj", "Ankita");
		graph.addFriend("Manoj", "Rakesh");
		graph.addFriend("Ravi", "Kuldeep");
		graph.addFriend("Ravi", "Manoj");
		graph.addFriend("Ankita", "Ravi");
		graph.addFriend("Ankita", "Amit");
		graph.addFriend("Ankita", "Neha");
		graph.addFriend("Manoj", "Neha");
		graph.addFriend("Kapil", "Sandeep");
		graph.addFriend("Kapil", "Imran");
		graph.addFriend("Kuldeep", "Ankita");
		
		//graph.mutualFriends("Ankita", "Manoj");
		graph.removeFriend("Amit", "Manoj");
		graph.printGraph();
	}
}

