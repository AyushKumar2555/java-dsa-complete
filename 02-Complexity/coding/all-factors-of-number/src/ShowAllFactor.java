public class ShowAllFactor 
{
	static void factors(int num)
	{
		//Write code to display all factors of specified number
		for(int c = 1; c <= num; c++)
		{
			if(num % c == 0)
				System.out.print(c +" ");
		}
		System.out.println();
	}
	public static void main(String[] args) 
	{
		factors(12);
	}
}
