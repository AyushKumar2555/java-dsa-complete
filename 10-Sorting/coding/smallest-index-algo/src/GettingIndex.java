public class GettingIndex 
{
	static int getSmallestElementIndex(int[] arr)
	{
		int j = 0;  
		for(int i = 1; i < arr.length; i++)
		{
			if(arr[i] < arr[j])
				j = i;
		}
		return j;
	}
	public static void main(String[] args) 
	{
		int[] arr = {101, 45, 11, 27, 5, 19, 6, 20};
		System.out.println(getSmallestElementIndex(arr));
	}
}
