import java.util.Arrays;

public class BubbleSort 
{
	static void sort(int[] arr)
	{
		int n = arr.length;
		int p = 1;
		while(p < n)
		{
			for(int i = 0; i < n - p; i++)
			{
				if(arr[i] > arr[i + 1])
				{
					int temp = arr[i];
					arr[i] = arr[i + 1];
					arr[i + 1] = temp;
				}
			}
			p++;
		}
	}
	public static void main(String[] args) 
	{
		int[] arr = {123, 90, 400, 12, 8, 17, 45, 11, 1};
		System.out.println("Before sorting");
		System.out.println(Arrays.toString(arr));
		sort(arr);
		System.out.println("\nAfter sorting");
		System.out.println(Arrays.toString(arr));
	}
}
