import java.util.ArrayList;

public class Inventory {
    private ArrayList<ItemStuff> items;

    public Inventory() {
        items = new ArrayList<>();
    }

    public void addItem(ItemStuff item) {
        items.add(item);
    }

    public void addItem(String name, int quantity, String type) {
        items.add(new Fruit(name, quantity, type));
    }

    /*public void addItem(String name, int quantity, int damage, String type) {
        items.add(new Weapon(name, quantity, damage, type));
    }*/

    public void displayItems() {
        for (ItemStuff item : items) {
            item.displayInfo();
        }
    }
}
