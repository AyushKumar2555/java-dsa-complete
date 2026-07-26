import java.util.Arrays;

public class BubbleSort2 
{
	static void sort(Employee[] arr)
	{
		int n = arr.length;
		for(int p = 1; p < n; p++)
		{
			for(int i = 0; i < n - p; i++)
			{
				if(arr[i].getName().compareTo(arr[i + 1].getName()) > 0)
				{
					Employee temp = arr[i];
					arr[i] = arr[i + 1];
					arr[i + 1] = temp;
				}
			}
		}
	}
	public static void main(String[] args) 
	{
		Employee[] arr = {new Employee("Manoj", 61000),
				new Employee("Amit", 56000),
				new Employee("Kuldeep", 67000),
				new Employee("Rahul", 60000),
				new Employee("Imran", 59000)};
		
		System.out.println("Before sorting");
		for(Employee emp: arr)
			System.out.println(emp);
		sort(arr);
		System.out.println("\nAfter sorting");
		for(Employee emp: arr)
			System.out.println(emp);
	}
}
