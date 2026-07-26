import java.util.*;

public class DfsDemo 
{
    private Map<Character, List<Character>> map;

    // Constructor
    public DfsDemo() 
    {
        map = new HashMap<Character, List<Character>>(); 
    }

    // Add city (undirected)
    private void addEdges(char src, char dest) 
    {
    	if(!map.get(src).contains(dest))
    		map.get(src).add(dest);
    	if(!map.get(dest).contains(src))
    		map.get(dest).add(src);
    }
    
    public void addVertex(char src, char dest)
    {
    	map.putIfAbsent(src, new ArrayList<Character>());
    	map.putIfAbsent(dest, new ArrayList<Character>());
    	addEdges(src, dest);
    }

    public void printGraph()
    {
    	for(Map.Entry<Character, List<Character>> me: map.entrySet())
    	{
    		System.out.print(me.getKey()+" :");
    		for(char value: me.getValue())
    			System.out.print(" -> "+value);
    		System.out.println();
    	}
    }
    public void dfsRecursive(char start)
    {
        Set<Character> visited = new HashSet<>();
        System.out.print("DFS (Recursive): ");
        dfsUtil(start, visited);
        System.out.println();
    }

    private void dfsUtil(char node, Set<Character> visited)
    {
        visited.add(node);
        System.out.print(node + " ");

        for (char neighbour : map.get(node))
        {
            if (!visited.contains(neighbour))
            {
                dfsUtil(neighbour, visited);
            }
        }
    }
    public void dfsStack(char start)
    {
        Set<Character> visited = new HashSet<>();
        Stack<Character> stack = new Stack<>();

        stack.push(start);
        System.out.print("DFS (Stack): ");

        while (!stack.isEmpty())
        {
            char node = stack.pop();

            if (!visited.contains(node))
            {
                visited.add(node);
                System.out.print(node + " ");

                // push neighbours in reverse order
                List<Character> neighbours = map.get(node);
                for (int i = neighbours.size() - 1; i >= 0; i--)
                {
                    char nbr = neighbours.get(i);
                    if (!visited.contains(nbr))
                        stack.push(nbr);
                }
            }
        }
        System.out.println();
    }
    public static void main(String[] args) 
    {
        DfsDemo g = new DfsDemo();
        g.addVertex('A', 'B');
        g.addVertex('A', 'D');
        g.addVertex('B', 'C');
        g.addVertex('B', 'E');
        g.addVertex('B', 'F');
        g.addVertex('D', 'E');
        g.addVertex('E', 'F');
        
        //g.dfsRecursive('A');
        g.dfsStack('A');

    }
}