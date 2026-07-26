public class LinkedList 
{
	private Node head;
	
	public void add(int element)
	{
		Node newNode = new Node(element);
		if(isEmpty())
		{
			head = newNode;
			return;
		}
		Node current = head;
		while(current.next != null)
		{
			current = current.next;
		}
		current.next = newNode;
	}
	public void displayElements()
	{
		if(isEmpty())
		{
			System.out.println("List is empty!");;
			return;
		}
		Node current = head;
		while(current != null)
		{
			System.out.print(current.data+" -> ");
			current = current.next;
		}
		System.out.println();
	}
	public boolean search(int element)
	{
		if(isEmpty())
			return false;
		Node current = head;
		while(current != null)
		{
			if(element == current.data)
				return true;
			current = current.next;
		}
		return false;
	}
	public boolean remove(int element)
	{
		if(isEmpty())
			return false;
		
		//If node to be deleted is head node
		if(element == head.data)
		{
			head = head.next;
			return true;
		}
		//If node to be deleted is not head node
		Node previous = head;
		Node current = head.next;
		while(current != null)
		{
			if(element != current.data)
			{
				previous = current;
				current = current.next;
			}
			else
			{
				previous.next = current.next;
				return true;
			}
		}
		return false;
	}
	public boolean isEmpty()
	{
		return (head == null);
	}
}
