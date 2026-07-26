public class Queue 
{
	private int[] queue;
	private int front;
	private int rear;
	private int size;
	private int capcity;
	
	public Queue(int capacity)
	{
		this.capcity = capacity;
		queue = new int[this.capcity];
		rear = -1;
		front = 0;
		size = 0;
	}
	public Queue()
	{
		this(10);
	}
	
	public void enqueue(int element)
	{
		if(isFull())
			throw new RuntimeException("Queue is Full!");
		rear ++;
		queue[rear] = element;
		size ++;
	}
	
	public int dequeue()
	{
		if(isEmpty())
			throw new RuntimeException("Queue is empty!");
		int data = queue[front];
		front ++;
		size --;
		return data;
	}
	
	public void display()
	{
		if(isEmpty())
			throw new RuntimeException("Queue is empty!");
		for(int i = front; i <= rear; i++)
		{
			System.out.print(queue[i]+" ");
		}
		System.out.println();
	}
		
	public int size()
	{
		return size;
	}
	public int peek()
	{
		if(isEmpty())
			throw new RuntimeException("Queue is empty!");
		return queue[front];
	}
	public boolean isEmpty()
	{
		return front > rear;
	}
	public boolean isFull()
	{
		return (rear == capcity -1);
	}
}
