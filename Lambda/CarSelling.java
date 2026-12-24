package Lambda;
import java.util.function.Predicate;

public class CarSelling {

	public static void main(String[] args) {
		
		String name = IO.readln();
		double price = Double.parseDouble(IO.readln());
		Integer mileage = Integer.parseInt(IO.readln());
		
		Car car = new Car(name, price, mileage);
		
		Predicate<Car> p = c -> c.price() <= 500000 && c.mileage() >= 20;
        
		boolean isEligble = p.test(car);
		
		if(isEligble)
		{
			IO.println(car.name() + " is eligible for sale");
		}
		else
		{
			IO.println(car.name() + " is not eligible for sale");
		}
	}
}