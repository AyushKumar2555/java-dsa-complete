import java.util.Arrays;

public class SelectionSort 
{
	static void sort(int[] arr)
	{
		int n = arr.length;
		for(int i = 0; i < n - 1; i++)
		{
			//Find index of smallest element and swap it with element at index i(first element of list)
			
			//Code to find index of smallest element
			int s = i;
			for(int j = s + 1; j < n; j++)
			{
				if(arr[j] < arr[s])
					s = j;
			}
			
			//Code to swap element at index i and s
			if(i != s)
			{
				int temp = arr[i];
				arr[i] = arr[s];
				arr[s] = temp;
			}
		}
	}
	public static void main(String[] args) 
	{
		int[] arr = {1, 101, 45, 11, 27, 5, 19, 6, 20};
		sort(arr);
		System.out.println(Arrays.toString(arr));
	}
}
