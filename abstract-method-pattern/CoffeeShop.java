abstract class CoffeeShop {
    abstract Coffee createCoffee();

    public Coffee orderCoffee() {
        return createCoffee();
    }
}