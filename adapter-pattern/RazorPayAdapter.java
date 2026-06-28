public class RazorPayAdapter implements PaymentService {
    RazoryPayGateway razorPay = new RazoryPayGateway();

    @Override
    public String pay(int amount, int customerId){
       boolean result = razorPay.makePayment(Double.valueOf(amount), Double.valueOf(customerId));
        
       if(result) return "SUCCESS";
       else return "FAILED";
    }
}
