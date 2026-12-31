package collection;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Scanner;

public class EmployeeDepartment {

	static Map<Integer,String> departments= new HashMap<>();
	
	
	public static void addEmployee(int id, String name)
	{
		departments.put(id, name);
	}
	public static Collection<String> getDepartments() {
	    return departments.values();
	}
    public static int totalEmployess()
    {
    	return departments.size();
    }

	public static void main(String[] args) {
		
       Scanner sc=new Scanner(System.in);
		
		int n=sc.nextInt();
		
		for(int i=0;i<n;i++)
		{
		   int id=sc.nextInt();
		   String name=sc.next();
		   addEmployee(id, name);
		}
		
		IO.print("Department: ");
		for(String dep: getDepartments())
		{
			IO.print(dep+", ");
		}
		
		IO.println("Count: "+totalEmployess());

	}

}
