package collection;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StudentMarks {

	public static Map<String,Integer> marks= new HashMap<>();

	public StudentMarks(Map<String, Integer> marks) {
		super();
		StudentMarks.marks = marks;
	}
	public static void addmarks(String name,int mark)
	{
		marks.put(name, mark);
	}
	public static int getmarks(String name)
	{
		if(marks.containsKey(name))
		{
			return marks.get(name);
		}
		else
		{
			return -1;
		}
	}
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		
		int n=sc.nextInt();
		
		for(int i=0;i<n;i++)
		{
			String name=sc.next();
			int marks=sc.nextInt();
			addmarks(name, marks);
		}
		
		String find=sc.next();
		IO.println(getmarks(find));
		
	}
	
	
}
