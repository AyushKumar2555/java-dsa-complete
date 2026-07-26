public class Stack 
{
	private int top;
	private int[] stack;
	public static final int DEFAULT_CAPACITY = 5;
	
	public Stack(int capacity)
	{
		top = -1;
		stack = new int[capacity];
	}
	public Stack()
	{
		this(DEFAULT_CAPACITY);
	}
	public int size()
	{
		return top + 1;
	}
	public boolean isEmpty()
	{
		return top == -1;
	}
	public boolean isFull()
	{
		return top == stack.length - 1;
	}
	public int peek()
	{
		if(isEmpty())
			throw new StackEmptyException("Stack has no element, so can not peek");
		return stack[top];
	}
	public void push(int element)
	{
		if(isFull())
			throw new StackFullException("Stack is full, so can not push element");
		stack[++top] = element;
	}
	public int pop()
	{
		if(isEmpty())
			throw new StackEmptyException("Stack has no element, so can not remove element");
		return stack[top--];
	}
}
