package coffeeshop;

import java.util.ArrayList;

// STEP 3 · Menu: the 8 things the shop sells.
//
// Open UML.md and find "Step 3 · Menu". The table there lists the 8 items, in order.
//   1 private field: items   (an ArrayList<MenuItem>)
//   1 constructor:   Menu(). It makes the list and adds the 8 items.
//   3 methods:       size(), getItem(int number), toString()
//
// Then drag check/coffeeshop/MenuTest.java into src/test/java/coffeeshop/ and run it.
// Commit message:  step 3: Menu



public class Menu {

    private final ArrayList<MenuItem> items;

    // Constructor that creates the menu and adds all eight menu items.
    public Menu() {
        items = new ArrayList<>();

        // Adds the five drink options to the menu.
        items.add(new Drink("Coffee", 2.00, 'S'));
        items.add(new Drink("Latte", 3.25, 'S'));
        items.add(new Drink("Cappuccino", 3.25, 'S'));
        items.add(new Drink("Hot Chocolate", 2.50, 'S'));
        items.add(new Drink("Iced Tea", 2.25, 'S'));

        // Adds the three food options to the menu.
        items.add(new Food("Bagel", 2.75, false));
        items.add(new Food("Blueberry Muffin", 2.50, false));
        items.add(new Food("Breakfast Sandwich", 4.50, false));
    }

    // Returns the total number of items in the menu.
    public int size() {
        return items.size();
    }

    // Returns the menu item at the requested position or null if the number is invalid.
    public MenuItem getItem(int number) {
        if (number < 1 || number > items.size()) {
            return null;
        }

        return items.get(number - 1);
    }

    // Returns a formatted String containing all menu items and their numbers.
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < items.size(); i++) {
            result.append((i + 1)).append(". ").append(items.get(i).toString()).append("\n");
        }
        return result.toString();
    }
}

