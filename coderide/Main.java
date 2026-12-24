package coderide;
import java.util.*;

public class Main {
    public static void main(String[] args) {
       
    	String arr[]=new String[3];
    	
    	for(int i=0;i<3;i++)
    	{
    		arr[i]=IO.readln();
    	}
    	
    	List<String>EmployeeList=List.of(arr);
    	
    	EmployeeNames e=new EmployeeNames(EmployeeList);
    	
    	String name=IO.readln();
    	e.removeName(name);
    	e.displayName();
    	
    
    }
}
class EmployeeNames
{
	List<String> EmployeeNames;

	public EmployeeNames(List<String> employeeNames) {
		super();
		EmployeeNames = employeeNames;
	}
	public void removeName(String name)
	{
		try
		{
			EmployeeNames.remove(name);
		}
		catch(UnsupportedOperationException e)
		{
			IO.println("Cannot modify list");
		}
	}
	public void displayName()
	{
		IO.println("Names: "+EmployeeNames);
	}
	
   
}