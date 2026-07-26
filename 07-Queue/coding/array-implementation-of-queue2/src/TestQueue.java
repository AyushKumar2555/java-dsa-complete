public class TestQueue 
{
	static void showStatus(Queue queue)
	{
		System.out.println("Queue Full status  : "+queue.isFull());
		System.out.println("Queue Empty status : "+queue.isEmpty());
		System.out.println("Queue size         : "+queue.size());
		System.out.println(queue.peek()+" is peek element of queue");
		queue.display();
	}
	public static void main(String[] args) 
	{
		Queue queue = new Queue(4);
		queue.enqueue(90);
		queue.enqueue(150);
		queue.enqueue(10);
		queue.enqueue(80);
		showStatus(queue);
		queue.dequeue();
		showStatus(queue);
		queue.enqueue(11);
		//queue.dequeue();
		//queue.dequeue();
		//queue.dequeue();
		//System.out.println("\nAfter removing front element");
		//showStatus(queue);
	}
}
