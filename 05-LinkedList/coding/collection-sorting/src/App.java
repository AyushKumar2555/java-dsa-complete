import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class App 
{
	public static void main(String[] args) 
	{
		String[] arr = {"Rakesh", "Manoj", "Hemant", "Amit", "David", "Kuldeep", "Imran"};
		List<String> list = Arrays.asList(arr);
		Collections.sort(list, (s1, s2)->s1.compareTo(s2));
		System.out.println(list);
	}
}
