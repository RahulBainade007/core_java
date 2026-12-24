package Array;

import java.util.Arrays;

public class CustomerComparator {

	public static void main(String[] args) {
	
		int size=Integer.parseInt(IO.readln("Enter array Size:-"));
		Customer customer[]=new Customer[size];
		
		
		for(int i=0;i<size;i++)
		{
			int id=Integer.parseInt(IO.readln("Enter Customer Id:- "));
			String name=IO.readln("Enter Customer name:- ");
			Double bill=Double.parseDouble(IO.readln("Enter Customer Bill:- "));
			
			customer[i]=new Customer(id,name,bill);
				
		}
		IO.println("Sort by Id");
		Arrays.sort(customer,(p1, p2)->Integer.compare(p1.id(), p2.id()));
		for(Customer c:customer)
		{
			IO.println(c);
		}
		Arrays.sort(customer,((p1, p2)->p1.name().compareTo(p2.name())));
 //====================================================================\
		IO.println("Sort by name");
		for(Customer c:customer)
		{
			IO.println(c);
		}
		
		//================================================================
		IO.println("Sort by Bill");
		Arrays.sort(customer,(p1, p2) ->Double.compare(p1.bill(),p2.bill()));
		
		for(Customer c:customer)
		{
			IO.println(c);
		}
		
		
	}

}
record Customer(int id,String name,Double bill)
{
	
}