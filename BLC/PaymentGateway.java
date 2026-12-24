package BLC;

public class PaymentGateway {

   
    public Payment initiatePayment(String paymentType) {
        if (paymentType == null || paymentType.trim().isEmpty()) {
            throw new IllegalArgumentException("Payment type cannot be null or empty.");
        }

        
        switch (paymentType.toLowerCase().trim()) {
            case "creditcard":
                return new CreditCardPayment(paymentType);   
            case "upi":
                return new UPIPayment(paymentType);      
            default: return null;
        }
    }
}
