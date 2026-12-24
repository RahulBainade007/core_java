package interface_BLC;

public class BikeRental implements Vehicle
{
	private String VehicleType;
BikeRental(String VehicleType)
{
	this.VehicleType= VehicleType;
}
	@Override
	public void Start() {
		IO.println("Initiating Bike  Rental...");
		IO.println("Starting Bike ...");
	}

	@Override
	public void calculateRent() {
		
		IO.println("Bike  rental cost is Rs. 800 per day");
		
	}

}
