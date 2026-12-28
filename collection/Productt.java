package collection;

public class Productt implements Comparable<Productt> 
{

	private String productName;
	private int price;
	
	
	public Productt(String productName, int price) {
		super();
		this.productName = productName;
		this.price = price;
	}


	@Override
	public int compareTo(Productt o) {
		
		return Integer.compare(this.price,o.price);
	}
	public void dispaly()
	{
		IO.println("Product Name: "+productName+" , Price: "+price);
	}
	

}
