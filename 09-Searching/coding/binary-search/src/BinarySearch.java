public class BinarySearch 
{
	//Time complexity O(log n) and Space complexity O(1)
	static int search(int[] arr, int key)
	{
		int left = 0;
		int right = arr.length - 1;
		while(left <= right)
		{
			int mid = (left + right) / 2;
			if(key == arr[mid])
				return mid;
			if(key < arr[mid])
				right = mid - 1;
			else 
				left = mid + 1;
		}
		return -1;
	}
	
	public static void main(String[] args) 
	{
		int[] x = {10, 45, 120, 500, 1200, 1300, 1450, 1900, 3450, 4000};
		int index = search(x, 100);
		if(index != -1)
			System.out.println("Element found at index "+index);
		else
			System.out.println("Element not found");
	}
}
