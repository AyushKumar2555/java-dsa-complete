public class LargestElement 
{
	static int getLargestNumber(int[] arr) 
	{
		int max = arr[0];
		for (int i = 1; i < arr.length; i++) 
		{
			if (arr[i] > max) 
			{
				max = arr[i];
			}
		}
		return max;
	}

	public static void main(String[] args) {
		int[] x = { 10, 700, 34, 6780, 90, 11, 45 };
		System.out.println(getLargestNumber(x));
		//TC : O(n)
		//SC: O(1)
	}
}
