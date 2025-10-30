import java.util.Scanner;
class InventoryManagement {
    static String[][] inventory = new String[10][2];
    static int itemCount = 0;
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("========== PROJECT 8: Inventory Management ==========");
        
        while (true) {
            System.out.println("\n1. Add Item  2. Update Quantity  3. Search Item  4. Delete Item  5. Display All  6. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            
            if (choice == 1) addItem(sc);
            else if (choice == 2) updateQuantity(sc);
            else if (choice == 3) searchItem(sc);
            else if (choice == 4) deleteItem(sc);
            else if (choice == 5) displayInventory();
            else if (choice == 6) break;
            else System.out.println("Invalid choice!");
        }
        
        sc.close();
    }
    
    static void addItem(Scanner sc) {
        if (itemCount >= 10) {
            System.out.println("Inventory full!");
            return;
        }
        System.out.print("Enter product name: ");
        String name = sc.nextLine();
        System.out.print("Enter quantity: ");
        String qty = sc.nextLine();
        
        inventory[itemCount][0] = name;
        inventory[itemCount][1] = qty;
        itemCount++;
        System.out.println("Item added successfully!");
    }
    
    static void updateQuantity(Scanner sc) {
        System.out.print("Enter product name: ");
        String name = sc.nextLine();
        for (int i = 0; i < itemCount; i++) {
            if (inventory[i][0].equals(name)) {
                System.out.print("Enter new quantity: ");
                inventory[i][1] = sc.nextLine();
                System.out.println("Updated successfully!");
                return;
            }
        }
        System.out.println("Product not found!");
    }
    
    static void searchItem(Scanner sc) {
        System.out.print("Enter product name: ");
        String name = sc.nextLine();
        for (int i = 0; i < itemCount; i++) {
            if (inventory[i][0].equals(name)) {
                System.out.println("Found: " + inventory[i][0] + " - Quantity: " + inventory[i][1]);
                return;
            }
        }
        System.out.println("Product not found!");
    }
    
    static void deleteItem(Scanner sc) {
        System.out.print("Enter product name: ");
        String name = sc.nextLine();
        for (int i = 0; i < itemCount; i++) {
            if (inventory[i][0].equals(name)) {
                for (int j = i; j < itemCount - 1; j++) {
                    inventory[j] = inventory[j + 1];
                }
                itemCount--;
                System.out.println("Item deleted successfully!");
                return;
            }
        }
        System.out.println("Product not found!");
    }
    
    static void displayInventory() {
        if (itemCount == 0) {
            System.out.println("Inventory is empty!");
            return;
        }
        System.out.println("\n--- Current Inventory ---");
        for (int i = 0; i < itemCount; i++) {
            System.out.println(inventory[i][0] + ": " + inventory[i][1] + " units");
        }
    }
}