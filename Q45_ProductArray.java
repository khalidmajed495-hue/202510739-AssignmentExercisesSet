class Product {
    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class Q45_ProductArray {
    public static void main(String[] args) {
        Product[] products = {
            new Product("Pen", 1.5),
            new Product("Notebook", 3.0),
            new Product("Bag", 15.0)
        };

        for (Product product : products) {
            System.out.println(product.name + " - " + product.price);
        }
    }
}
