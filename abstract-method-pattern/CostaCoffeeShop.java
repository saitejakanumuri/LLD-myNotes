class CostaCoffeeShop extends CoffeeShop {
    
    @Override
    Coffee createCoffee() {
        return new CostaLatte();
    }
}