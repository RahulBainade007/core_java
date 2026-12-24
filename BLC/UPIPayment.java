package BLC;

public class UPIPayment implements Payment
{
	private String paymentType;
	UPIPayment(String paymentType)
	{
		this.paymentType=paymentType;
	}
	
	public void processPayment()
	{   
		IO.println("Initiating UPI payment");
		IO.println("Processing UPI payment...");
	}
	public void applayDiscount()
	{
		IO.println("Applying 5% discount for UPI payment");
	}

}
