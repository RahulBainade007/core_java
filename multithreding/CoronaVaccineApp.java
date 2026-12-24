package multithreding;



public class CoronaVaccineApp {
    public static void main(String[] args) {

        Userr user1 = new Userr("raj", 35, false);
        Userr user2 = new Userr("rahul", 25, true);

        Thread thread1 = new Thread(new Runnable() {
            public void run() {
                try {
                    user1.bookDose();
                } catch (RuntimeException e) {
                    System.out.println(e.getMessage());
                }
            }
        });

        Thread thread2 = new Thread(new Runnable() {
            public void run() {
                try {
                    user2.bookDose();
                } catch (RuntimeException e) {
                    System.out.println(e.getMessage());
                }
            }
        });

        thread1.start();
        thread2.start();
    }
}
