package multithreding01;

public class ATMMachine {

	public static void main(String[] args) {
		
	Account a= new Account(0);
	
	Depositor t1= new Depositor(a);
	Drawer t2=new Drawer(a);
	
	
	t2.start();
	t1.start();
		
	}

}
