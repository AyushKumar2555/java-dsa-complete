public class LinkedList 
{
	private Node head;
	public LinkedList()
	{
		head = null;
	}
	
	//Method to add element in linked list
	public void add(int element)
	{
		Node newNode = new Node(element);
		//If tree is empty then make this node head node
		if(isEmpty())
		{
			head = newNode;
			System.out.println("Node("+element+") has been added as head node");
			return;
		}
		//If list is not empty then make newNode to next of last node
		//Assign reference of newNode to next field of last node
		//Find reference of last node
		Node current = head;
		while(current.next != null)
		{
			current = current.next;
		}
		current.next = newNode;
		System.out.println("Node("+element+") has been added to the next of node("+current.data+")");
	}
	public boolean search(int element)
	{
		if(isEmpty())
			return false;
		Node current = head;
		while(current != null)
		{
			if(current.data == element)
			{
				return true;
			}
			current = current.next;
		}
		return false;
	}
	public boolean isEmpty()
	{
		return (head == null);
	}
	public void showElements()
	{
		Node current = head;
		while(current != null)
		{
			System.out.print(current.data+" --> ");
			current = current.next;
		}
		System.out.println();
	}
}
