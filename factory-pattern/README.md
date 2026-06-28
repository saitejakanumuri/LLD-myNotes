It is a design pattern which is used to create objects without exposing the object creation logic to the client.
  
       Parent     Factory Class    Client1 
    |    |   |                     
   c1    c2  c3                     Client2

   c1,c2,c3 are the components of parent, 
   client1,client2 want to use the objects c1,c2,c3. but shouldn't have tight-coupling/creation of objects directly in their class. which violates S in solid principle. and increase in size of file for object creation logic.
    ex:

    public class OrderService {
    // EmailNotification email = new EmailNotification();
    // SMSNotification sms = new SMSNotification();
    // //size grows
    // public void sendEmailNotification() {
    //     email.send();
       
    // }

    // public void sendSMSNotification() {
    //      sms.send();
    // }
    }

   Instead we create a factory class, that handles the creation of objects required. NotificationFactory.java

