import java.util.Arrays;

public class MergeSort 
{
	static void sort(int[] arr)
	{
		sort(arr, 0, arr.length - 1);
	}
	private static void sort(int[] arr, int left, int right)
	{
		if(left < right)
		{
			//Find mid index
			int mid = (left + right) / 2;
			
			//Recursively sort left half
			sort(arr, left, mid);
			
			//Recursively sort right half
			sort(arr, mid + 1, right);
			
			//Merge sorted arrays
			merge(arr, left, mid, right);
		}
	}
	private static void merge(int[] arr, int left, int mid, int right)
	{
		//Sizes of two subarrays
		int n1 = mid - left + 1;
		int n2 = right - mid; 
		
		//Create two temporary arrays
		int[] x = new int[n1];
		int[] y = new int[n2];
		
		//Copy element into temp arrays
		for(int i = left, j = 0; i <= mid; i++, j++)
			x[j] = arr[i];
		
		for(int i = mid + 1, j = 0; i <= right; i++, j++)
			y[j] = arr[i];
		
		//Merging two subarrays
		int i = 0, j= 0, k = left;
		while(i < n1 && j < n2)
		{
			if(x[i] < y[j])
				arr[k++] = x[i++];
			else	
				arr[k++] = y[j++];
		}
		
		//Copies rest element
		while(i < n1)
			arr[k++] = x[i++];
		
		while(j < n2)
			arr[k++] = y[j++];
	}
	public static void main(String[] args) 
	{
		int[] arr = {90, 80, 45, 3, 11, 8, 56};
		sort(arr);
		System.out.println(Arrays.toString(arr)); 
	}
}
