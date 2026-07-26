public class LinkedList<E> 
{
	private Node<E> head;
	
	public void add(E element)
	{
		Node<E> newNode = new Node<E>(element);
		if(isEmpty())
		{
			head = newNode;
			return;
		}
		Node<E> current = head;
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
		Node<E> current = head;
		while(current != null)
		{
			System.out.print(current.data+" -> ");
			current = current.next;
		}
	}
	public boolean search(E element)
	{
		if(isEmpty())
			return false;
		Node<E> current = head;
		while(current != null)
		{
			if(element.equals(current.data))
				return true;
			current = current.next;
		}
		return false;
	}
	public boolean isEmpty()
	{
		return (head == null);
	}
}
