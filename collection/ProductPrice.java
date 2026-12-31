package collection;

import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ProductPrice {
	 static Map<String,Double> prices= new HashMap<String, Double>();

	public ProductPrice(Map<String, Double> prices) {
		super();
		this.prices = prices;
	}
	
	public static void addProduct(String name, double price)
	{
		prices.put(name, price);
	}
	public static double findPrice(String name)
	{
		if(prices.containsKey(name))
		{
			return prices.get(name);
		}
		else
		{
			return -1;
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		int n=sc.nextInt();
		
		for(int i=0;i<n;i++)
		{
			String name=sc.next();
			double price=sc.nextDouble();
			addProduct(name, price);
		}
	 DecimalFormat df = new DecimalFormat("0.####"); 
		String find=sc.next();
		IO.println(df.format(findPrice(find)));
	}
	
	

}
