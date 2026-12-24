package BLC;

public class PaymentGatewayUsingInterface {

	public static void main(String[] args) 
	{
		PaymentGateway pg = new PaymentGateway();
		String paymentType =IO.readln("Enter Payment Type : UPI / Credit Card :- ");
	
		 Payment payment = pg.initiatePayment(paymentType);

	        if(payment != null)
	        {
	        	
	            payment.processPayment();
	            payment.applayDiscount();
	        }else
	        {
	        	IO.println("Invalid payment type selected!");
	        }

	}

}
