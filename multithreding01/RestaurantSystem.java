
package multithreding01;

public class RestaurantSystem {

    public static void main(String[] args) {

        String name = IO.readln("Enter Restaurant Name:- ");
        String order = IO.readln("enter food you want to Order:- ");

        Restaurant r = new Restaurant(name, order);

        Waiter t1 = new Waiter(r);
        Chef t2 = new Chef(r);

        t1.start();
        t2.start();
    }
}

class Restaurant {

    private String name;
    private String order;
    private boolean isOrderReady = false;

    public Restaurant(String name, String order) {
        this.name = name;
        this.order = order;
    }

    public String getRestaurantName() {
        return name;
    }

    public synchronized void placeOrder() {

        IO.println("Welcome to " + name + " Restaurant!!!");
        IO.println("Waiter: Placed order for " + order);

        try {

            while (!isOrderReady) {
                wait();
            }

            IO.println("Waiter: Serving the " + order);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized void prepareOrder() {

        IO.println("Chef: Preparing " + order);
        try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        IO.println("Chef: " + order + " is ready!");

        isOrderReady = true;

        notifyAll();
    }
}

class Waiter extends Thread {

    private Restaurant restaurant;

    public Waiter(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    @Override
    public void run() {
        restaurant.placeOrder();
    }
}

class Chef extends Thread {

    private Restaurant restaurant;

    public Chef(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    @Override
    public void run() {
        restaurant.prepareOrder();
    }
}
