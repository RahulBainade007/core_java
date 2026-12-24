package Lambda;
import java.util.function.Predicate;

public class productmain {

	public static void main(String[] args) {
		
		int noofProduct=Integer.parseInt(IO.readln());
		
		Product prod []=new Product [noofProduct];
		
		for(int i=0;i<noofProduct ; i++)
		{
			String name=IO.readln();
			int price=Integer.parseInt(IO.readln());
			Product p1 = new Product(name,price);
		    prod[i]=p1;	
		}
	
		Predicate<Product> pi = obj -> obj.price()>1000;
		
		for(Product e: prod)
		{
			if(pi.test(e))
			{
				IO.print(e.name());
			}
		}
	
	
	}

}
