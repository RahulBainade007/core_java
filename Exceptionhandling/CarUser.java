package Exceptionhandling;

public class CarUser {

    public static void main(String[] args) {
        IO.println("Enter your choice:- ");
        IO.println("1:- Car stopped");
        IO.println("2:- Car punctured");
        IO.println("3:- Car is Heated");

        int userChoice = Integer.parseInt(IO.readln());

        switch (userChoice) {
            case 1 -> {
                IO.println("Enter status (stop / go): ");
                String status = IO.readln();
                try {
                    CarTest.stop(status);
                } catch (CarStoppedException e) {
                    IO.println(e.getMessage());
                }
            }
            case 2 -> {
                IO.println("Enter status (puncture / move): ");
                String status = IO.readln();
                try {
                    CarTest.puncture(status);
                } catch (CarPunctureException e) {
                    IO.println(e.getMessage());
                }
            }
            case 3 -> {
                IO.println("Enter engine temperature: ");
                int heat = Integer.parseInt(IO.readln());
                try {
                    CarTest.carHeat(heat);
                } catch (CarHeatException e) {
                    IO.println(e.getMessage());
                }
            }
            default -> IO.println("Invalid choice!");
        }
    }
}