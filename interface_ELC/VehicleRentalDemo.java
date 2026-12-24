package interface_ELC;

import interface_BLC.Vehicle;
import interface_BLC.VehicleRentalGateway;

public class VehicleRentalDemo {

	public static void main(String[] args) {
	
		VehicleRentalGateway v=new VehicleRentalGateway();
		String vehicleType=IO.readln("Enter Vehicle Type [Car/ Bike]: ");
		
	   Vehicle Vehicle=v.getVehicle(vehicleType);
		
		 if(Vehicle != null)
	        {
	        	Vehicle.Start();
	        	Vehicle.calculateRent();

	        }else
	        {
	        	IO.println("Invalid Vehicle type selected!");
	        }

		
	}

}
