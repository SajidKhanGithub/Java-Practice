package in.sajid.test;
/*Product Inventory Management
Suppose in a Product Inventory We have a list of products with (name, price, quantity). 
You have to calculate the total cost of all products which are in stock.*/
public class Product {
	private String name;
    private int quantity;
    private double price;
    Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }
    public int getQuantity() {
        return quantity;
    }

}
