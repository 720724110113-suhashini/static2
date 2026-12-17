class Product {
    int productId;
    String name;
    double price;

    static double taxPercentage = 18.0;

    // Static block
    static {
        System.out.println("Inventory Management System Loaded!");
    }

    // Constructor
    Product(int id, String n, double p) {
        productId = id;
        name = n;
        price = p;
    }

    // Static method to calculate final price
    static double calculateFinalPrice(double price) {
        return price + (price * taxPercentage / 100);
    }

    // Change tax percentage
    static void changeTax(double tax) {
        taxPercentage = tax;
    }

    // Display product details
    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + name);
        System.out.println("Price: Rs. " + price);
        System.out.println("Final Price: Rs. "
                + calculateFinalPrice(price));
        System.out.println();
    }

    public static void main(String[] args) {

        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);
        Product p3 = new Product(103, "Headphone", 2000);

        System.out.println("\nBefore Tax Revision:");
        System.out.println("Tax: " + taxPercentage + "%");

        p1.display();
        p2.display();
        p3.display();

        // Change tax percentage
        changeTax(12.0);

        System.out.println("After Tax Revision:");
        System.out.println("Updated Tax: " + taxPercentage + "%");

        p1.display();
        p2.display();
        p3.display();

        // Calculate price without creating object
        System.out.println("Final price for Rs.1000: Rs. "
                + calculateFinalPrice(1000));
    }
}
