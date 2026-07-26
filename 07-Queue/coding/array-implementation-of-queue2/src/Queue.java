public class Queue 
{
	private int[] queue;
	private int front;
	private int rear;
	private int size;
	private int capacity;
	
	public Queue(int capacity)
	{
		this.capacity = capacity;
		queue = new int[this.capacity];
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
		rear = (rear + 1) % capacity;
		queue[rear] = element;
		size ++;
	}
	
	public int dequeue()
	{
		if(isEmpty())
			throw new RuntimeException("Queue is empty!");
		int data = queue[front];
		front = (front + 1) % capacity;
		size --;
		return data;
	}
	
	public void display()
	{
		if(isEmpty())
			throw new RuntimeException("Queue is empty!");
		for(int i = 0; i < size ; i++)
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
		return size == 0;
	}
	public boolean isFull()
	{
		return size == capacity;
	}
}
