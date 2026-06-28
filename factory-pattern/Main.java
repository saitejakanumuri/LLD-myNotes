package factory-pattern;

public class Main {
    OrderService orderServiceClient = new OrderService();
    orderServiceClient.sendNotification();

    DeliveryService deliveryServiceClient = new DeliveryService();
    deliveryServiceClient.sendNotification();
}
