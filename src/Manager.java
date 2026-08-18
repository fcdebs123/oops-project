public class Manager {
    private Product[] products;
    private int count;

    public Manager(int capacity) {
        products = new Product[capacity];
        count = 0;

    }

    public void addProduct(Product p){
        if (count<products.length){
            products[count]=p;
            count++;
        }else{
            System.out.println("Cart is full, cannot add more products");
        }
    }

    public void showCart(){
        for(int i=0;i<count;i++){
            products[i].display();
        }
    }

    public double calculateTotal(){
        double total=0;
        for(int i=0;i<count;i++){
            total=total+products[i].applyDiscount(10);
        }
        return total;
    }
}
