public abstract class Product implements Discountable {
    private String name;
    private double price;
    private final int productId;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getProductId() {
        return productId;
    }

    public Product(String name, double price, int productId) {
        this.name = name;
        this.price = price;
        this.productId = productId;
    }

    public abstract String getCategory();//we are not sure of categorry for that reson it was kept abstaeact


    public void display() {
        System.out.println("[" + getCategory() + "]" + getName() + "]" + getPrice() + "]"+ getProductId());
    }
}
