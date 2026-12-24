package BLC;

public class CreditCardPayment implements Payment
{
      private String paymentType;
      
      CreditCardPayment(String PaymentType)
      {
    	  this.paymentType=paymentType;
      }
      
	public void processPayment()
	{   
		IO.println("Initiating Credit Card payment...");
		IO.println("Processing Credit Card payment...");
	}
	public void applayDiscount()
	{
		IO.println("Applying 10% discount for Credit Card payment");
	}
}
