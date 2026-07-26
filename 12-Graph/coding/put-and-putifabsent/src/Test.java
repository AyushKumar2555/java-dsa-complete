import java.util.HashMap;
import java.util.Map;

public class Test 
{
	public static void main(String[] args) 
	{
		Map<String, String> map = new HashMap<String, String>();
		map.putIfAbsent("Rehan", "8810436568");
		map.putIfAbsent("Rehan", "7388855117");
		System.out.println(map);
	}
}
