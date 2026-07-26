public class FindSum 
{
	static int findSum(int num)
	{
		int sum = 1;
		for(int ctr = 2; ctr <= num; ctr++)
		{
			sum += ctr;
		}
		return  sum;
	}
	public static void main(String[] args) 
	{
		System.out.println(findSum(20));
	}
}
