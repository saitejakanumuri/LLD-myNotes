class StarbucksShop implements CoffeeShop { 

    @Override
    public Coffee createCoffee() {
        return new StarbucksCoffee();
    }

    @Override
    public Tea createTea() {
        return new StarbucksTea();
    }
}