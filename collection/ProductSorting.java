package collection;

import java.util.ArrayList;
import java.util.Collections;

public class ProductSorting {

	public static void main(String[] args) {
		
		 int n=Integer.parseInt(IO.readln());
	     
	     ArrayList<Productt> ProductList=new ArrayList<Productt>();
	     
	     for(int i=0;i<n;i++)
	     {
	    
	    	 String name=IO.readln();
	    	 int price=Integer.parseInt(IO.readln());
	         Productt p=new Productt(name, price);
	    	 ProductList.add(p);
	     }
	     Collections.sort(ProductList);
	     
	     for (Productt product : ProductList) 
	     {
		    product.dispaly();	
		}
	}

}
