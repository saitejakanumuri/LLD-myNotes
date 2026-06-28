public class PaymentClient {
    PaymentService payment;
    public PaymentClient(PaymentService service){
        this.payment=service;
    }
    public void makePayment(){
        String result = payment.pay(100,1);
        if(result.equals("SUCCESS")){
            System.out.println(("Payment done success/"));
        }else{
            System.out.println("Payment Failed, Use another Payment Gateway");
        }
    }
}
