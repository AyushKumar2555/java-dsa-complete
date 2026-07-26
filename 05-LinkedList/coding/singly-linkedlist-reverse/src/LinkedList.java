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
	public void printElements()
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
	
	public int size()
	{
		int count = 0;
		Node current = head;
		while(current != null)
		{
			count++;
			current = current.next;
		}
		return count;
	}
	
	//Method to add node in beginning
	public void addFirst(int element)
	{
		Node newNode = new Node(element);
		if(head == null)
		{
			head = newNode;
			return;
		}
		newNode.next = head;
		head = newNode;
	}
	
	//Method to add node in end
	public void addLast(int element)
	{
		Node newNode = new Node(element);
		if(head == null)
		{
			head = newNode;
			return;
		}
		//Find address of last node
		Node current = head;
		while(current.next != null)
		{
			current = current.next;
		}
		current.next = newNode;
	}
	public void add(int index ,int element)
	{
		int x = size();
		if(index < 0 || index > x)
			throw new IndexOutOfBoundsException("Size: "+x+", Index: "+index);
		
		//If index is 0
		if(index == 0)
		{
			addFirst(element);
			return;
		}
		
		//If index is equal to size
		if(index == x)
		{
			addLast(element);
			return;
		}
		
		Node newNode = new Node(element);
		//If list has no node
		if(head == null)
		{
			head = newNode;
			return;
		}
		//Find reference of given index node and previous node
		Node current = head;
		Node previous = null;
		for(int c = 0; c < index; c++)
		{
			previous = current;
			current = current.next;
		}
		previous.next = newNode;
		newNode.next = current;
	}
	public void reverse()
	{
		if(size() <= 1)
			return;
		Node cur = head;
		Node next = null;
		Node prev = null;
		while(cur != null)
		{
			next = cur.next;
			cur.next = prev;
			prev = cur;
			cur = next;
		}
		head= prev;
	}
}
