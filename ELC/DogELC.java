package ELC;

import BLC.Dog;

public class DogELC {

	public static void main(String[] args) {
		Dog d=new Dog();
		d.name="bobby";
		d.height=3.3;
		d.age=2;
		d.getDogInformation();
		d.bark();
	}

}
