public class PrintNaturalNumbersDemo 
{
	static int ctr = 1;
	public static void printNum(int num)
	{
		if(ctr <= num)
		{
			System.out.println(ctr);
			ctr++;
			printNum(num);
		}
	}
	public static void main(String[] args) 
	{
		printNum(5);
	}
}
