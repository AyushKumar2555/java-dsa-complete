import java.util.*;

public class Graph 
{
	private int verices;
	private LinkedList<Integer>[] adjList;
	
	public Graph(int vertices)
	{
		this.verices = vertices;
		adjList = new LinkedList[vertices];
		for(int i = 0; i < vertices; i++)
		{
			adjList[i] = new LinkedList<>();
		}
	}
	
	public void addEdge(int source, int destination)
	{
		adjList[source].add(destination);
		adjList[destination].add(source);
	}
	public void printGraph()
	{
		for(int i = 0; i < verices; i++)
		{
			System.out.print("Vertex "+ i + ":");
			LinkedList<Integer> neighbourList = adjList[i];
			for(Integer neighbor: neighbourList)
			{
				System.out.print(neighbor+" ");
			}
			System.out.println();
		}
	}
}
