public class Test 
{
	public static void main(String[] args) 
	{
		Queue queue = new Queue();
		queue.enqueue(90);
		queue.enqueue(20);
		queue.enqueue(5);
		queue.enqueue(120);
		queue.enqueue(6);
		queue.display();
		System.out.println("Peek element : "+queue.peek());
		System.out.println("Total elements : "+queue.size());
		System.out.println(queue.dequeue());
		System.out.println("Peek element : "+queue.peek());
		System.out.println("Total elements : "+queue.size());
	}
}
