package multithreding01;

public class votinglistpanel {

	public static void main(String[] args) {
	
		votinglistcon voter1=new votinglistcon("rahul",25,"true");
		votinglistcon voter2=new votinglistcon("rahul",25,"true");
		
		Thread thread1 = new Thread(new Runnable() {
            public void run() {
                try {
                    voter1.conformation();
                } catch (RuntimeException e) {
                    System.out.println(e.getMessage());
                }
            }
        });
		
		
		Thread thread2 = new Thread(new Runnable() {
            public void run() {
                try {
                    voter1.conformation();
                } catch (RuntimeException e) {
                    System.out.println(e.getMessage());
                }
            }
        });
		
thread1.start();
thread2.start();
	}

}
