public class LinkedList 
{
	private Node head;
	private Node tail;
	
	//Method to append node in the list
	public void add(int element)
	{
		Node newNode = new Node(element);
		if(isEmpty())
		{
			head = tail = newNode;
			return;
		}
		tail.next = newNode;
		newNode.previous = tail;
		tail = newNode;
	}
	public void printForward()
	{
		if(isEmpty())
		{
			return;
		}
		Node current = head;
		while(current != null)
		{
			System.out.print(current.data+" -> ");
			current = current.next;
		}
		System.out.println("null");
	}
	public void printBackward()
	{
		if(isEmpty())
		{
			return;
		}
		Node current = tail;
		while(current != null)
		{
			System.out.print(current.data+" -> ");
			current = current.previous;
		}
		System.out.println("null");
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
	
	//Method to delete first node
	public boolean removeFirst()
	{
		if(head == null)
			return false;
		if(head == tail)
		{
			head = tail = null;
			return true;
		}
		Node deletedNode = head;
		head = head.next;
		head.previous = null;
		deletedNode.next = null;
		return true;		
	}
	
	//Method to delete last node
	public boolean removeLast()
	{
		if(head == null)
			return false;
		if(head == tail)
		{
			head = tail = null;
			return true;
		}
		Node deletedNode = tail;
		tail = tail.previous;
		tail.next = null;
		deletedNode.previous = null;
		return true;
	}
	
	public void addFirst(int element)
	{
		Node newNode = new Node(element);
		if(head == null)
		{
			head = tail = newNode;
			return;
		}
		newNode.next = head;
		head.previous = newNode;
		head = newNode;
	}
	public void addLast(int element)
	{
		Node newNode = new Node(element);
		if(tail == null)
		{
			head = tail = newNode;
			return;
		}
		tail.next = newNode;
		newNode.previous = tail;
		tail = newNode;
	}
	public boolean isEmpty()
	{
		return (head == null);
	}
}
