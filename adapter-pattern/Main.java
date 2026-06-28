
class Main {
    public static void main(String args[]) {
        new PaymentClient(new RazorPayAdapter()).makePayment();
    }
}