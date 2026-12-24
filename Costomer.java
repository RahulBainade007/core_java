
public class Costomer {

	protected String customername;
	protected String Customerid;
	protected double balance;
	protected account account;
	public Costomer(String customername, String customerid, double balance, account account) {
		super();
		this.customername = customername;
		Customerid = customerid;
		this.balance = balance;
		this.account = account;
	}
	@Override
	public String toString() {
		return "Costomer [customername=" + customername + ", Customerid=" + Customerid + ", balance=" + balance
				+ "]";
	}
	
	
}
