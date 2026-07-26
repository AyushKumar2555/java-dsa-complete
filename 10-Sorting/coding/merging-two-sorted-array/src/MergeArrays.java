import java.util.Arrays;

public class MergeArrays 
{
	static int[] merge(int[] a,int [] b)
	{
		int[] c = new int[a.length + b.length];
		int i = 0, j = 0, k = 0;
		while(i < a.length && j < b.length)
		{
			if(a[i] < b[j])
			{
				c[k] = a[i];
				i++; k++;
			}
			else
			{
				c[k] = b[j];
				j++; k++;
			}
		}
		
		//Copies rest element
		while(i < a.length)
		{
			c[k] = a[i];
			i++; k++;
		}
		while(j < b.length)
		{
			c[k] = b[j];
			j++; k++;
		}
		return c;
	}
	public static void main(String[] args) 
	{
		int[] x = {3, 45, 80, 90};
		int[] y = {8, 11, 56};
		int[] z= merge(x, y);
		System.out.println(Arrays.toString(z));
	}
}
