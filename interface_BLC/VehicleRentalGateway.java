package interface_BLC;

public class VehicleRentalGateway 
{
public Vehicle getVehicle(String VehicleType)
{
	switch(VehicleType.toLowerCase())
	{
	case "car": return new CarRental(VehicleType);
	case "bike":return new BikeRental(VehicleType);
	default :return null;
	}
	
}
}
