public class Queue 
{
	private Node rear;
	private Node front;
	private int size;
	
	public Queue()
	{
		rear = null;
		front = null;
		size = 0;
	}
	
	public boolean isEmpty()
	{
		return size == 0; 
	}
	
	public int size()
	{
		return size;
	}
	
	public void enqueue(int element)
	{
		Node newNode = new Node(element);
		if(isEmpty())
		{
			rear = newNode;
			front = newNode;
			size++;
			return;
		}
		rear.next = newNode;
		rear = newNode;
		size ++;
	}
	
	public int peek()
	{
		if(isEmpty())
			throw new QueueEmptyException("Queue is empty");
		return front.data;
	}
	
	public int dequeue()
	{
		if(isEmpty())
			throw new QueueEmptyException("Queue is empty");
		int data = front.data;
		if(size == 1)
			front = rear = null;
		else
			front = front.next;
		size--;
		return data;
	}
	
	public void display()
	{
		if(isEmpty())
		{
			System.out.println("Queue is empty");
			return;
		}
		Node current = front;
		while(current != null)
		{
			System.out.print(current.data+" ");
			current = current.next;
		}
		System.out.println();
	}
}
