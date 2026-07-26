import java.util.Arrays;
import java.util.Scanner;

public class QuickSort 
{
	static void sort(int[] arr)
	{
		sort(arr, 0, arr.length - 1);
	}
	private static void sort(int[] arr, int left, int right)
	{
		if(left < right)
		{
			int pi = partition(arr, left, right);
			sort(arr, left, pi - 1);
			sort(arr, pi + 1, right);
		}
	}
	private static int partition(int[] arr, int left, int right)
	{
		int i = left -1;
		int pivot = arr[right];
		for(int j = left; j < right; j++)
		{
			if(arr[j] < pivot)
			{
				i++;
				if(i != j)
					swap(arr, i ,j);
			}
		}
		swap(arr, i + 1, right);
		System.out.println("Pivot element : "+pivot);
		System.out.println(Arrays.toString(arr)); 
		new Scanner(System.in).nextLine();
		return i + 1;
	}
	private static void swap(int[] arr, int i, int j)
	{
		int temp = arr[i];
		arr[i] = arr[j];
		arr[j] = temp;
	}
	public static void main(String[] args) 
	{
		int[] arr = {100, 20, 90, 500, 34, 11, 8, 12, 56, 1, 25};
		sort(arr);
		System.out.println(Arrays.toString(arr)); 
	}
}
