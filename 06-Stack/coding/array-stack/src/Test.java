public class Test 
{
	public static void main(String[] args) 
	{
		Stack stack = new Stack();
		stack.push(80);
		stack.push(40);
		stack.push(11);
		stack.push(1);
		System.out.println("Removed element : "+stack.pop());
		System.out.println("Removed element : "+stack.pop());
		System.out.println("Size of stack  : "+stack.size());
		System.out.println("Top element of stack : "+stack.peek());
	}
}
