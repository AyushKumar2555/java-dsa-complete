public class LinearSearch 
{
	//Time complexity O(n) and Space complexity O(1)
	static int search(int[] arr, int key)
	{
		int n = arr.length;
		for(int i = 0; i < n; i++)
		{
			if(arr[i] == key)
				return i;
		}
		return -1;
	}
	
	public static void main(String[] args) 
	{
		int[] x = {10, 1, 90, 123, 67, 134, 800, 78, 15};
		int index = search(x, 12);
		if(index != -1)
			System.out.println("Element found at index "+index);
		else
			System.out.println("Element not found");
	}
}
