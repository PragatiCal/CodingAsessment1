import java.util.*;

class Inventory {
    private int id;
    private String purchaseDate;
    private double cost;

    public Inventory(int id, String purchaseDate, double cost) {
        this.id = id;
        this.purchaseDate = purchaseDate;
        this.cost = cost;
    }

    public int getId() {
        return id;
    }

    public String getPurchaseDate() {
        return purchaseDate;
    }

    public double getCost() {
        return cost;
    }
}

class InventoryDetails {
    private int id;
    private int inventoryId;
    private String details;

    public InventoryDetails(int id, int inventoryId, String details) {
        this.id = id;
        this.inventoryId = inventoryId;
        this.details = details;
    }

    public int getInventoryId() {
        return inventoryId;
    }

    public String getDetails() {
        return details;
    }
}

class InventoryService {

    private List<Inventory> inventoryList;
    private List<InventoryDetails> detailsList;

    public InventoryService(List<Inventory> inventoryList,
                            List<InventoryDetails> detailsList) {
        this.inventoryList = inventoryList;
        this.detailsList = detailsList;
    }

    public void getInventoryDetails(String startDate, String endDate) {

        boolean found = false;

        System.out.println("\nInventory Report:\n");

        for (Inventory inventory : inventoryList) {

            if (inventory.getPurchaseDate().compareTo(startDate) >= 0 &&
                inventory.getPurchaseDate().compareTo(endDate) <= 0) {

                for (InventoryDetails detail : detailsList) {

                    if (detail.getInventoryId() == inventory.getId()) {
                        found = true;

                        System.out.println("{");
                        System.out.println("\"inventoryId\": " + inventory.getId() + ",");
                        System.out.println("\"purchaseDate\": \"" + inventory.getPurchaseDate() + "\",");
                        System.out.println("\"cost\": " + inventory.getCost() + ",");
                        System.out.println("\"inventoryDetails\": \"" + detail.getDetails() + "\"");
                        System.out.println("}");
                        System.out.println();
                    }
                }
            }
        }

        if (!found) {
            System.out.println("No inventory found between given dates.");
        }
    }
}

public class Problem1{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<Inventory> inventoryList = new ArrayList<>();
        List<InventoryDetails> detailsList = new ArrayList<>();

        System.out.print("Enter number of inventory records: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter Inventory " + (i + 1) + " details:");

            System.out.print("Enter Inventory ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Purchase Date (yyyy-mm-dd): ");
            String purchaseDate = sc.nextLine();

            System.out.print("Enter Cost: ");
            double cost = sc.nextDouble();

            inventoryList.add(new Inventory(id, purchaseDate, cost));
        }

        System.out.print("\nEnter number of inventory detail records: ");
        int m = sc.nextInt();

        for (int i = 0; i < m; i++) {
            System.out.println("\nEnter Inventory Detail " + (i + 1) + ":");

            System.out.print("Enter Detail ID: ");
            int id = sc.nextInt();

            System.out.print("Enter Inventory ID (foreign key): ");
            int inventoryId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Inventory Detail: ");
            String detail = sc.nextLine();

            detailsList.add(new InventoryDetails(id, inventoryId, detail));
        }

        sc.nextLine();

        System.out.print("\nEnter Start Date (yyyy-mm-dd): ");
        String startDate = sc.nextLine();

        System.out.print("Enter End Date (yyyy-mm-dd): ");
        String endDate = sc.nextLine();

        InventoryService service =
                new InventoryService(inventoryList, detailsList);

        service.getInventoryDetails(startDate, endDate);

        sc.close();
    }
}