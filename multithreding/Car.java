package multithreding;

public class Car implements Runnable

{

	protected String name;
	protected PetrolPump petrolPump;
	
	
	
	public Car(String name,PetrolPump petrolPump) {
		super();
		this.name = name;
		this.petrolPump= petrolPump;
	}



	@Override
	public void run() {
		// TODO Auto-generated method stub
		petrolPump.refillCar(name);
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}


	

