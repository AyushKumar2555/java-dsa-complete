import java.util.Arrays;

public class BubbleSort2 
{
	static void sort(String[] arr)
	{
		int n = arr.length;
		int p = 1;
		while(p < n)
		{
			for(int i = 0; i < n - p; i++)
			{
				if(arr[i].compareTo(arr[i + 1]) > 0)
				{
					String temp = arr[i];
					arr[i] = arr[i + 1];
					arr[i + 1] = temp;
				}
			}
			p++;
		}
	}
	public static void main(String[] args) 
	{
		String[] arr = {"Rakesh", "Hemant", "Alok", "Suman", "Imran", "David", "Sandeep", "Kuldeep"};
		System.out.println("Before sorting");
		System.out.println(Arrays.toString(arr));
		sort(arr);
		System.out.println("\nAfter sorting");
		System.out.println(Arrays.toString(arr));
	}
}
