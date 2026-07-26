public class BinarySearch 
{
	static int search(int[] arr, int key, int left, int right)
	{
		if(left > right)
			return -1;
		int mid = (left + right) / 2;
		if(key == arr[mid])
			return mid;
		if(key < arr[mid])
			return search(arr, key, left, mid - 1);
		else
			return search(arr, key, mid + 1, right);
					
	}
	
	public static void main(String[] args) 
	{
		int[] x = {10, 45, 120, 500, 1200, 1300, 1450, 1900, 3450, 4000};
		int index = search(x, 120, 0, x.length - 1);
		if(index != -1)
			System.out.println("Element found at index "+index);
		else
			System.out.println("Element not found");
	}
}
