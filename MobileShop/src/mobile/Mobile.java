package mobile;

public class Mobile {
    private int id;
    private String name;
    private double price;
    private int quantity;

    public Mobile(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    public void setQuantity(int quantity) { this.quantity = quantity; }

    @Override
    public String toString() {
        String status = (quantity > 0) ? "Available" : "Out of Stock";
        return id + " | " + name +
               " | Price: Rs." + price +
               " | Quantity: " + quantity +
               " | " + status;
    }
}
