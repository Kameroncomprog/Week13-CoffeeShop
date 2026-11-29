package coffeeshop;

// STEP 1 · MenuItem: one thing you can buy at the coffee shop.
//
// Open UML.md and find "Step 1 · MenuItem". Build everything in that table:
//   2 private fields:  name, price
//   1 constructor:     MenuItem(String name, double price)
//   4 methods:         getName(), getPrice(), isDrink(), toString()
//
// Then drag check/coffeeshop/MenuItemTest.java into src/test/java/coffeeshop/ and run it.
// Commit message when it is all green:  step 1: MenuItem
public class MenuItem {
    public String name;
    public double price;

    MenuItem(String name, double price){
        this.name = name;
        this.price = price;
    }
    // method String called getName that returns the value this.name what it is doing is calling the private string variable name in this method.
    String getName(){
        return this.name;
    }
    //Double method called getPrice that has no parameters and returns the private variable price
    double getPrice(){
        return this.price;
    }
    // boolean condition method isDrink that has no parameters and returns false
    boolean isDrink(){
        return false;
    }
    // public method String named toString that has no parameters and returns private variable name + str concadenation  - $ while being string formatted and calls getPrice variable
    public String toString(){
        return this.name + " - $" + String.format("%.2f", getPrice());
    }

}
