import java.util.Arrays;

public class Problem1 
{
	static int[] getTwoArraySum(int[] x, int[] y)
	{
		int n = x.length; 
		int[] z = new int[n];
		
		for(int i = 0; i < n; i++)
		{
			z[i] = x[i] + y[i];
		}
		
		return z;
	}
	public static void main(String[] args) 
	{
		int[] a = {1, 2, 3};
		int[] b = {5, 6, 7};
		int[] c = getTwoArraySum(a, b);
		System.out.println(Arrays.toString(c));
	}
}
