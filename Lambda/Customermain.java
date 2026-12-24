package Lambda;

import java.util.function.Predicate;

public class Customermain {

	public static void main(String[] args) {
		
		int num = Integer.parseInt(IO.readln("enter no of Customer"));
		
		Customer arr []=new Customer[num];
		
		for(int i=0;i<num;i++)
		{
			String name = IO.readln("enter Customer name");
			int creditScore = Integer.parseInt(IO.readln("enter Customer Score"));
			
			Customer c=new Customer(name,creditScore);
			arr[i]=c;
			
		}
		
		Predicate<Customer> pi = customer -> customer.creditScore() > 700;
		
		for(Customer e: arr)
		{
			if(pi.test(e))
			{
				IO.println(e.name());
			}
		}
	}

}
