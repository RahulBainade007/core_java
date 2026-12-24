package multithreding;

import java.util.Scanner;

public class PetrolPumpSimulation {

    public static void main(String[] args) throws InterruptedException {
     

       int noOfCar=Integer.parseInt(IO.readln("Enter number of car: "));
       

        PetrolPump petrolPump = new PetrolPump();
        Car[] cars = new Car[noOfCar];
   
        for (int i = 0; i < noOfCar; i++) {
            
        	String name=IO.readln("Enter car Name: ");
            cars[i] = new Car(name, petrolPump);

        }
        
        Thread[] th=new Thread[cars.length];
        
        for(int i=0;i<th.length;i++)
        {
        	th[i]=new Thread(cars[i]);
        	th[i].start();
        	th[i].join();
        }
         
//        for (Car c: cars ) 
//        {
//            Thread t = new Thread(c);
//            t.start();
//            try {
//                t.join();
//            } catch (InterruptedException e) {
//                Thread.currentThread().interrupt();
//                e.printStackTrace();
//            }
//        }

       

       System.out.println("All cars have finished refilling.");
    }
}
