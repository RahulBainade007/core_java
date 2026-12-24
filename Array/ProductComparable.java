package Array;

import java.util.Arrays;


public class ProductComparable {

	public static void main(String[] args) {
       
		int size=Integer.parseInt(IO.readln("Enter array Size:-"));
		Product product[]=new Product[size];
		
		
		for(int i=0;i<size;i++)
		{
			int id=Integer.parseInt(IO.readln("Enter Product Id: "));
			String name=IO.readln("Enter Product name:- ");
			Double price=Double.parseDouble(IO.readln("Enter Product Price: "));
			
			product[i]=new Product(id,name,price);
				
		}
		Arrays.sort(product,(p1,p2)->Double.compare(p1.price(),p2.price()));
		
		for(Product productt :product)
		{
			IO.println(productt);
		}

	}

}
record Product(int id, String name,double price)
{
	
}