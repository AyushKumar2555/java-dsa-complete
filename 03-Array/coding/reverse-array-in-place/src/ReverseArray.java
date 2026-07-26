import java.util.Arrays;

public class ReverseArray 
{
	static void reverse(int[] arr) 
	{
		int i = 0;
		int j = arr.length - 1;
		while(i < j)
		{
			//swap
			int temp = arr[i];
			arr[i] = arr[j];
			arr[j] =temp;
			i++;
			j--;
		}
	}

	public static void main(String[] args) 
	{
		int[] x = { 10, 700, 34, 67, 90, 11, 45 };
		System.out.println(Arrays.toString(x));
		reverse(x);
		System.out.println(Arrays.toString(x));
	}
}
