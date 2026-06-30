class Main {
    public static void main(String[] args) {
        CoffeeShop coffeeShop = new StarbucksShop();
        Coffee coffee = coffeeShop.orderCoffee();
        coffee.prepare();
    }
}