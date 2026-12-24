package Array;

public class ProductArrayDemo {

	public static void main(String[] args) {
		
		int size=Integer.parseInt(IO.readln("Enter Array size :- "));
		Product product[]= new Product[size];
		
		
		for(int i=0;i<size;i++)
		{
			int id=Integer.parseInt(IO.readln("Enter Product  ID :- "));
			String name=IO.readln("Enter Product name:- ");
			double price=Double.parseDouble(IO.readln("Enter Product Price :- "));
			
			product[i]=new Product(id, name, price);
		}
		
		int productid=Integer.parseInt(IO.readln("Enter Product Id to Serach:- "));
		//findProduct(product,productid);
		
		boolean found=false;
		for(Product p:product)
		{
			if(p.id()==productid)
			{
				IO.print("Product Found:- "+p);
				found=true;
				
			}
		}
		
		if(!found)
		{
			IO.println("Product With ID "+productid+" not found");
		}
	}
		
		
		

}
record Product(int id,String name,double price)
{
	

}