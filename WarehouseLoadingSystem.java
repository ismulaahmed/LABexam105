package yohoo;

import java.util.ArrayDeque;
import java.util.Scanner;

public class WarehouseLoadingSystem {

    private static ArrayDeque<Item> warehouseStack = new ArrayDeque<>();
    private static ArrayDeque<Truck> truckQueue = new ArrayDeque<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nWarehouse Loading System Menu:");
            System.out.println("[1] Store item");
            System.out.println("[2] View warehouse stack");
            System.out.println("[3] Register arriving truck");
            System.out.println("[4] View waiting trucks");
            System.out.println("[5] Load next truck");
            System.out.println("[0] Exit");
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: storeItem(scanner); break;
                case 2: viewWarehouseStack(); break;
                case 3: registerTruck(scanner); break;
                case 4: viewWaitingTrucks(); break;
                case 5: loadNextTruck(); break;
                case 0: System.out.println("Exiting program..."); return;
                default: System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    private static void storeItem(Scanner scanner) {
        System.out.print("Enter item code: ");
        String code = scanner.nextLine();
        System.out.print("Enter item name: ");
        String name = scanner.nextLine();
        System.out.print("Enter item quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        Item item = new Item(code, name, quantity);
        warehouseStack.push(item);
        System.out.println("Item stored successfully.");
    }

    private static void viewWarehouseStack() {
        if (warehouseStack.isEmpty()) {
            System.out.println("Warehouse stack is empty.");
        } else {
            System.out.println("Items in warehouse stack:");
            for (Item item : warehouseStack) {
                System.out.println(item);
            }
        }
    }

    private static void registerTruck(Scanner scanner) {
        System.out.print("Enter truck plate: ");
        String plate = scanner.nextLine();
        System.out.print("Enter driver name: ");
        String driver = scanner.nextLine();

        Truck truck = new Truck(plate, driver);
        truckQueue.offer(truck);
        System.out.println("Truck registered successfully.");
    }

    private static void viewWaitingTrucks() {
        if (truckQueue.isEmpty()) {
            System.out.println("No trucks waiting.");
        } else {
            System.out.println("Waiting trucks:");
            for (Truck truck : truckQueue) {
                System.out.println(truck);
            }
        }
    }

    private static void loadNextTruck() {
        if (warehouseStack.isEmpty() || truckQueue.isEmpty()) {
            System.out.println("Cannot load truck. Ensure there are items and trucks.");
        } else {
            Item item = warehouseStack.pop();
            Truck truck = truckQueue.poll();
            System.out.println("Loading truck...");
            System.out.println("Item loaded: " + item);
            System.out.println("Truck loaded: " + truck);
        }
    }
}
