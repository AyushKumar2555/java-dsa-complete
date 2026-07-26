public class DistinctCharacter2 
{
	static String distinct(String str)
	{
		StringBuffer buffer = new StringBuffer();
		boolean[] seen = new boolean[256];
		for(int i = 0; i < str.length(); i++)
		{
			char ch = str.charAt(i);
			if(!seen[ch])
			{
				buffer.append(ch);
				seen[ch] = true;
			}
		}
		return buffer.toString();
	}
	public static void main(String[] args) 
	{
		String x = "abcabdab";
		String y = distinct(x);
		System.out.println(y);
	}
}
