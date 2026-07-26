import java.util.Currency;

class CircularLinkedList 
{
    static class Node 
    {
        String data;
        Node next;

        Node(String data) 
        {
            this.data = data;
            this.next = null;
        }
    }
    Node head = null;
    Node tail = null;

    // Append node
    void add(String data) 
    {
        Node newNode = new Node(data);
        // If list is empty
        if (head == null) 
        {
        	head = newNode;
        	tail = newNode;
        	newNode.next = head;
        } 
        else 
        {
        	tail.next = newNode;
        	newNode.next = head;
        	tail = newNode;
        }
    }

    // Display elements
    public void printElemets() 
    {
        if (isEmpty()) 
        {
            System.out.println("List is empty");
            return;
        }

        Node current = head;
        do 
        {
            System.out.print(current.data + " -> ");
            current = current.next;
        } 
        while (current != head);
        System.out.println("Back to head");
    }
    
    public boolean search(String element)
    {
    	if(isEmpty())
    		return false;
    	Node current = head;
    	do
    	{
    		if(element.equalsIgnoreCase(current.data))
    			return true;
    		current = current.next;
    	}
    	while(current != head);
    	return false;
    }
    
    public boolean remove(String element)
    {
    	if(isEmpty())
    		return false;
    	
    	Node previous = null;
    	Node current = head;
    	do
    	{
    		if(element.equalsIgnoreCase(current.data))
    		{
    			if(current == head && current == tail)
    			{
    				head = tail = null;
    			}
    			
    			//If current is head node
    			else if(current == head)
    			{
    				head = head.next;
    				tail.next = head;
    			}
    			//If current is tail node
    			else if(current == tail)
    			{
    				previous.next = head;
    				tail = previous;
    			}
    			else
    				previous.next = current.next; 
    			return true;
    		}
    		previous = current;
    		current = current.next;
    	}
    	while(current != head);
    	return false;
    }
    
    public boolean isEmpty()
    {
    	return (head == null);
    }
    public static void main(String[] args) 
    {
        CircularLinkedList list = new CircularLinkedList();
        list.add("Amit");
        list.add("Manoj");
        list.add("Rakesh");
        list.add("Kuldeep");

        //System.out.println(list.search("Rehan")?"Found":"Not found");
        //System.out.println(list.search("Manoj")?"Found":"Not found");
        list.printElemets();
        System.out.println(list.remove("Manoj"));
        System.out.println(list.remove("Amit"));
        System.out.println(list.remove("Rakesh"));
        System.out.println(list.remove("Kuldeep"));
        list.printElemets();
    }
}