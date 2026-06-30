class CostaShop implements CoffeeShop {
    @Override
    public Coffee createCoffee() {
        return new CostaCoffee();
    }
    @Override
    public Tea createTea() {
        return new CostaTea();
    }
}