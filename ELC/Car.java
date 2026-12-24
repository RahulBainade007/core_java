package ELC;

import BLC.carBLC;

public class Car {

    public static void main(String[] args) {

        carBLC c = new carBLC();

        c.name = "i20";
        c.model = 2025;
        c.color = "White";

        c.getCarInformation();
        c.drive();
    }
}