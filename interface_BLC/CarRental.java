package interface_BLC;

public class CarRental implements Vehicle
{
private String VehicleType;
CarRental(String VehicleType)
{
	this.VehicleType=VehicleType;
}
	@Override
	public void Start() {
		IO.println("Initiating Car Rental...");
		IO.println("Starting Car...");
	}

	@Override
	public void calculateRent() {
		
		IO.println("Car rental cost is Rs. 2000 per day");
	}

}
