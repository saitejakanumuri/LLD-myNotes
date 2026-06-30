class StarbucksShop extends CoffeeShop {
    
    @Override
    Coffee createCoffee() {
        return new StarBucksLatte();
        
    }
}