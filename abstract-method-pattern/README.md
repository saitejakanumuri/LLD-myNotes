Factory method pattern is about delegating object creation to subclassses.

Simple factory:
One factory creates every product.
Every new coffee requires modifying always CoffeeFactory.

if (brand.equals("CCD"))
    return new CCDLatte();
else return new StarBucksLatte();
.
.
.

The factory keeps growing.

2. Factory Method
Instead of one giant factory, every shop knows how to create its own coffee.

example;
           CoffeeShop (Creator)
                 |
      -------------------------
      |                       |
 StarbucksShop          CostaShop
      |                       |
 creates                creates
      |                       |
StarbucksLatte         CostaLatte

abstract class CoffeeShop {
    //factory method
    abstract Coffee createCoffee();

    public void orderCoffee() {
        Coffee coffee = createCoffee();
    }
}

class StarbucksShop extends CoffeeShop {

    @Override
    Coffee createCoffee() {
        return new StarbucksLatte();
    }
}
Notice there is no if-else.

Simple Factory: One factory decides which object to create using conditions.

Factory Method: Each subclass decides how to create its own object by overriding a factory method.

Who is the factory?
Class       	Role
CoffeeShop	    Creator (declares the factory method)
StarbucksShop	Concrete Creator (actual factory)
CostaShop	    Concrete Creator (actual factory)
createCoffee()	Factory Method
StarbucksLatte	Concrete Product
CostaLatte	    Concrete Product


Think of it this way

CoffeeShop is like a template:

"Every coffee shop must know how to create coffee."

But it doesn't know which coffee.

Each subclass fills in the details:

StarbucksShop → creates StarbucksLatte
CostaShop → creates CostaLatte

So, if someone asks, "Where is the factory?"

In Simple Factory: CoffeeFactory itself is the factory.
In Factory Method: The concrete creator classes (StarbucksShop, CostaShop) act as the actual factories, while CoffeeShop provides the common framework and defines the factory method





