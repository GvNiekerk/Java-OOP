public class Main {
    public static void main(String[] args) {

        Inventory inventory = new Inventory();
//        Item item1 = new Item("Apples", 20);
//        Item item2 = new Item("Bananas", 10);
//
//        Item item3 = new Item("Generic Item", 5);
//        Fruit fruit = new Fruit("Apple", 13, "Fuji");
//        Weapon weapon = new Weapon("Sword", 2, 50, "Melee");
//        Weapon gun = new Weapon("Revolver", 1, 150, "Firearm");

//        inventory.addItem(item1);
//        inventory.addItem(item2);
//        inventory.addItem(item3);
        inventory.addItem("Apple", 13, "Fuji");
        //inventory.addItem("Sword", 2, 50, "Melee");
        //inventory.addItem("Revolver", 1, 150, "Firearm");

//        inventory.addItem(fruit);
//        inventory.addItem(weapon);
//        inventory.addItem(gun);

        inventory.displayItems();

    }
}
