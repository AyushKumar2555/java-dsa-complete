public class LinearSearch 
{
	static int search(int[] arr, int key, int index)
	{
		if(index >= arr.length)
			return -1;
		if(arr[index] == key)
			return index;
		return search(arr, key, index + 1);
	}
	
	public static void main(String[] args) 
	{
		int[] x = {10, 1, 90, 123, 67, 134, 800, 78, 15};
		int index = search(x, 15, 0);
		if(index != -1)
			System.out.println("Element found at index "+index);
		else
			System.out.println("Element not found");
	}
}
