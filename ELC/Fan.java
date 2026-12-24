package ELC;

import BLC.switchOn;

public class Fan {

    public static void main(String[] args) {

        switchOn m = new switchOn();

        m.name = "Bajaj";
        m.coil = "Brown";
        m.Wings = 3;

        m.switchon();
        m.switchoff();
    }
}