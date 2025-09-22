package act;
import java.util.ArrayDeque;
import java.util.Scanner;

class Package {
    private String id;
    private String description;
    private int weight;

    public Package(String id, String description, int weight) {
        this.id = id;
        this.description = description;
        this.weight = weight;
    }

    @Override
    public String toString() {
        return id + " | " + description + " | " + weight + "kg";
    }
}

class Truck {
    private String plateNumber;
    private String driver;

    public Truck(String plateNumber, String driver) {
        this.plateNumber = plateNumber;
        this.driver = driver;
    }

    @Override
    public String toString() {
        return "Truck " + plateNumber + " | Driver: " + driver;
    }
}

public class WarehouseManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayDeque<Package> packageStack = new ArrayDeque<>();
        ArrayDeque<Truck> truckQueue = new ArrayDeque<>();

        int choice;
        do {
            System.out.println("\n=== Warehouse Loading System ===");
            System.out.println("[1] Store package");
            System.out.println("[2] View stored packages");
            System.out.println("[3] Register arriving truck");
            System.out.println("[4] View waiting trucks");
            System.out.println("[5] Load next truck");
            System.out.println("[0] Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter package ID: ");
                    String pid = sc.nextLine();
                    System.out.print("Enter description: ");
                    String desc = sc.nextLine();
                    System.out.print("Enter weight (kg): ");
                    int weight = sc.nextInt();
                    sc.nextLine();
                    Package p = new Package(pid, desc, weight);
                    packageStack.push(p);
                    System.out.println("Stored: " + p);
                    break;

                case 2:
                    if (packageStack.isEmpty()) {
                        System.out.println("No packages stored in the warehouse.");
                    } else {
                        System.out.println("\nTOP");
                        for (Package pkg : packageStack) {
                            System.out.println(pkg);
                        }
                        System.out.println("BOTTOM");
                    }
                    break;

                case 3:
                    System.out.print("Enter truck plate number: ");
                    String plate = sc.nextLine();
                    System.out.print("Enter driver name: ");
                    String driver = sc.nextLine();
                    Truck truck = new Truck(plate, driver);
                    truckQueue.add(truck);
                    System.out.println("Registered: " + truck);
                    break;

                case 4:
                    if (truckQueue.isEmpty()) {
                        System.out.println("No trucks waiting at the warehouse.");
                    } else {
                        System.out.println("\nFRONT");
                        for (Truck t : truckQueue) {
                            System.out.println(t);
                        }
                        System.out.println("REAR");
                    }
                    break;

                case 5:
                    if (packageStack.isEmpty() || truckQueue.isEmpty()) {
                        System.out.println("Cannot load: Missing package or truck.");
                    } else {
                        Package loadP = packageStack.pop();
                        Truck loadT = truckQueue.poll();
                        System.out.println("Loaded: " + loadP + " → " + loadT);
                        System.out.println("Remaining packages: " + packageStack.size());
                        System.out.println("Remaining trucks waiting: " + truckQueue.size());
                    }
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);

        sc.close();
    }
}