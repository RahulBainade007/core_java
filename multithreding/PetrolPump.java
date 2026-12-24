package multithreding;

public class PetrolPump {

public synchronized void refillCar(String carName)
{
	IO.println(carName+" started refilling...");

	
	try {
		Thread.sleep(3000);
		IO.println(carName+" completed refilling!.");
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
	//	e.printStackTrace();
		IO.println(carName+" refilling! fail");
	}
}
}
