import java.util.Arrays;

public class InsertionSort 
{
	static void sort(int[] arr)
	{
		int n = arr.length;
		for(int i = 1; i < n; i++)
		{
			int j = i - 1;
			int first = arr[i];
			while(j >= 0 && first < arr[j])
			{
				arr[j + 1] =arr[j];
				j --;
				
			}
			arr[j + 1] = first;
		}
	}
	public static void main(String[] args) 
	{
		int[] arr = {1, 101, 45, 11, 27, 5, 19, 6, 20};
		sort(arr);
		System.out.println(Arrays.toString(arr));
	}
}
