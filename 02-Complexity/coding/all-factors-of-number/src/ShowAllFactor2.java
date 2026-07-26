public class ShowAllFactor2 
{
	static void factors(int num)
	{
		//Write code to display all factors of specified number
		for(int c = 1; c * c <= num; c++)
		{
			if(num % c == 0)
			{
				System.out.print(c +" ");
				int q = num / c;
				if(q != c)
					System.out.print(q +" ");	
			}
		}
		System.out.println();
	}
	public static void main(String[] args) 
	{
		factors(16);
	}
}
