class Main {
    public static void main(String[] args) {
        CoffeeShop coffeeShop = new StarbucksShop();
        Coffee coffee = coffeeShop.createCoffee();
        coffee.prepare();
        Tea tea = coffeeShop.createTea();
        tea.prepare();
    }
}