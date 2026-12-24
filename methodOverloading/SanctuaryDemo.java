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
public int calculateTotalPrice(int quantity) 
{
    return cost*quantity;
}
}