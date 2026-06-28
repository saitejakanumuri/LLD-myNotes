public class StripeAdapter implements PaymentService {
    StripeGateway stripe = new StripeGateway();
    
    @Override
    public String pay(int amount, int customerId){
        int result = stripe.doPayment(Double.valueOf(amount), customerId);
        
        if(result==1) return "SUCCESS";
        else return "FAILED";
    }    
}
