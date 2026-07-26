public class DistinctCharacter 
{
	static String distinct(String str)
	{
		StringBuffer buffer = new StringBuffer();
		for(int i = 0; i < str.length(); i++)
		{
			char ch = str.charAt(i);
			if(buffer.indexOf(String.valueOf(ch)) == -1)
				buffer.append(ch);
		}
		return buffer.toString();
	}
	public static void main(String[] args) 
	{
		String x = "allahabad";
		String y = distinct(x);
		System.out.println(y);
	}
}
