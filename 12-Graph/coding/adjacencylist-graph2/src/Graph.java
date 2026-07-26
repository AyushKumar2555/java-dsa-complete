import java.util.*;

public class Graph 
{
	private Map<String, List<String>> adjList;
	
	public Graph()
	{
		adjList = new LinkedHashMap<String, List<String>>();
	}
	
	public void addFriend(String personName, String friendName)
	{
		adjList.putIfAbsent(personName, new ArrayList<String>());
		adjList.putIfAbsent(friendName, new ArrayList<String>());
		
		adjList.get(personName).add(friendName);
		adjList.get(friendName).add(personName);
		
	}
	public void printGraph()
	{
		Set<String> set = adjList.keySet();
		for(String name: set)
		{
			System.out.print(name+" : ");
			List<String> friendList = adjList.get(name);
			for(String friend: friendList)
			{
				System.out.print(friend+", ");	
			}
			System.out.println();
		}
	}

	public void mutualFriends(String person1, String person2) 
	{
		List<String> friend1List = adjList.get(person1);
		List<String> friend2List = adjList.get(person2);
		boolean mutualFriendfound = false;
		System.out.println("Mutual friends of "+person1+" and "+person2);
		for(String friend : friend1List)
		{
			if(friend2List.contains(friend))
			{
				System.out.println(friend);
				mutualFriendfound = true;
			}
		}
		if(!mutualFriendfound)
			System.out.println("No mutual friend");
			
	}

	public void removeFriend(String person1, String person2)
	{
		if(adjList.containsKey(person1) && adjList.containsKey(person2))
		{
			List<String> friend1List = adjList.get(person1);
			if(friend1List.contains(person2)) 
			{
				List<String> friend2List = adjList.get(person2);
				friend1List.remove(person2);
				friend2List.remove(person1);
			}
			else
				System.out.println("Both "+person1+" and "+person2+" are not friends");
		}
		else
			System.out.println("Not in graph");
	}
}
