Adapter Design Pattern
It is a structural design pattern that allows 2 incompatible systems or interfaces to work together.

Suppose, your application (client) wants to use 1 or more services that are not compatiable to your code/design. then we have to use this adapter design pattern which acts as middleware sends the request as per service format and converts the response from service to designated client(application) format.

ex:
 1.your payment application has pay() method as has many payment gateways() ex: stripe, razorPay, paypal, paypay etc...
 2.all gateways have different methodName, params, returnType that doesn't be same for all.
 3a .if 1 gateway is only option then we can tight-couple in our paymentService. like below.

  class StripeGateway {
    public int makePayment(Double amount, Double customerId) {
        return 1; //success
    }
  }

  class PaymentService {
    StripeGateway stripe = new StripeGateway();

    public String pay(Double amount, int customerId) {
        int result = stripe.makePayment(amount, Double.valueOf(customerId));
        if(result==1) return "SUCCESS";
        return "FAILED";
    }
  }

  3b. unlike if we have supporting more payment methods. then we need to handle large if-else, return  of 3rd party method response.

  for this we have to use adapter enables as plug & play format.
  I have created a PaymentAdapter for each paymentService. like StripeAdapter, RazorPayAdapter which implements the PaymentService and internally connects with 3rd party/ PaymentGateway and returns in client response format.
          
          Client (Application Code)
                    |
                    | calls
                    v
             Target Interface
                    ^
                    |
                 Adapter
                    |
                    | converts request
                    v
               Adaptee (Existing class)