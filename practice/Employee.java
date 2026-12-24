package practice;

public class main
{
	public static void main(String[] args)
	{
		int choice=Integer.parseInt(IO.readln());
		String itemName=IO.readln();
		double cost=Double.parseDouble(IO.readln());
		
		
		switch(choice)
		{
			case 1->
			{
				 String Manufacturer=IO.readln();
				 int quantity=Integer.parseInt(IO.readln());
				 Gadget g= new Gadget(itemName, cost, Manufacturer);
				 g.displayDetails();
				 g.calculateTotalPrice(quantity);
			}
			case 2->
			{
				String size=IO.readln();
				 int quantity=Integer.parseInt(IO.readln());
			     Apparel a=new Apparel(itemName, cost, size);
				 a.displayDetails();
				 a.calculateTotalPrice(quantity);
			}
			
			
		}
	}
}




class Item
{
    protected String itemName;
    protected double cost; 

public Item(String itemName, double cost) {
		super();
		this.itemName = itemName;
		this.cost = cost;
	}

public void displayDetails()
{
    IO.println("Enter Item Name: "+itemName);
    IO.println("Enter Cost: "+cost);
}
public double calculateTotalPrice(int quantity) 
{
    return cost*quantity;
}
}


class Gadget extends Item
{
 protected String manufacturer;

 public Gadget(String itemName, double cost, String manufacturer) {
	super(itemName, cost);
	this.manufacturer = manufacturer;
 }
 
 public void displayDetails()
 {
	 IO.println("Gadget Details: ");
     IO.println("Enter Item Name: "+itemName);
     IO.println("Enter Cost: "+cost);
     IO.println("Manufacturer: "+manufacturer);
 }
 
}

class Apparel extends Item
{
 protected String size;

 public Apparel(String itemName, double cost, String size) {
	super(itemName, cost);
	this.size = size;
 }
 
 public void displayDetails()
 {
	 IO.println("Apparel Details: ");
     IO.println("Enter Item Name: "+itemName);
     IO.println("Enter Cost: "+cost);
     IO.println("Size: "+size);
 }
 
}