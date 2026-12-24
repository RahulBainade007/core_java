package BLC;

public class aggregation {

	public static void main(String[] args) 
	{

		customer c=new customer("Rahul","101");
		IO.print(c);
		order o=new order(101,205.0,c);
		IO.print(o);


	}

}

class customer
{
	
	private String customername;
	private String customerid;
	
	
	
	public customer(String customername, String customerid) {
		super();
		this.customername = customername;
		this.customerid = customerid;
		
	}


	@Override
	public String toString() {
		return "customer [customername=" + customername + ", customerid=" + customerid +"]";
	}
	
	
	
}
