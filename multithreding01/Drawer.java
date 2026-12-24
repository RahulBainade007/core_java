package multithreding01;

public class Drawer extends Thread
{
	 private Account account;

	 public Drawer(Account account) {
		super();
		this.account = account;
	 }

	 @Override
	 public void run()
	 {
		
		 int withdrawals[] ={100, 1500, 600, 2000};
		 
		 
		 for(int w: withdrawals)
		 {
			 account.withdraw(w);
			 try {
				sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		 }
	 }
	
}
class Depositor extends Thread
{
	  private Account account;

	  public Depositor(Account account) {
		super();
		this.account = account;
	  }
	  
		 @Override
		 public void run()
		 {
			
			 int deposits []  ={200,1000,600,2000,5000};
			 
			 
			 for(int d: deposits)
			 {
				 account.deposit(d);
				 try {
					sleep(1000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			 }
		 }
	  
}
