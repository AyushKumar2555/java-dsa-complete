public class FindSum3 
{
	static int findSum(int r1, int r2)
	{
		int total = r2 - r1 + 1;
		return total * (r1 + r2) / 2;
	}
	public static void main(String[] args) 
	{
		System.out.println(findSum(10, 15));
	}
}
