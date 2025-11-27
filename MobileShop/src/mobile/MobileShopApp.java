package mobile;

import java.util.Scanner;

public class MobileShopApp {
    public static void main(String[] args) {

        MobileInventoryManager inventory = new MobileInventoryManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Mobile Shop Management =====");
            System.out.println("1. Add Mobile");
            System.out.println("2. Sell Mobile");
            System.out.println("3. Restock Mobile");
            System.out.println("4. Search Mobile");
            
            System.out.println("5. Show All Mobiles");
            System.out.println("6. Delete Mobile");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Mobile ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // consume newline

                    System.out.print("Enter Mobile Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();

                    inventory.addMobile(new Mobile(id, name, price, quantity));
                    break;

                case 2:
                    System.out.print("Enter Mobile ID to sell: ");
                    int sellId = sc.nextInt();

                    System.out.print("Enter quantity to sell: ");
                    int qty = sc.nextInt();

                    inventory.sellMobile(sellId, qty);
                    break;

                case 3:
                    System.out.print("Enter Mobile ID to restock: ");
                    int restockId = sc.nextInt();

                    System.out.print("Enter quantity to add: ");
                    int restockQty = sc.nextInt();

                    inventory.restockMobile(restockId, restockQty);
                    break;

                case 4:
                    System.out.print("Enter Mobile ID to search: ");
                    int searchId = sc.nextInt();

                    inventory.searchMobile(searchId);
                    break;

                case 5:
                    inventory.showAllMobiles();
                    break;

                case 6:
                    System.out.print("Enter Mobile ID to delete: ");
                    int deleteId = sc.nextInt();
                    inventory.deleteMobile(deleteId);
                    break;

                case 7:
                    System.out.println("Exiting... Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
