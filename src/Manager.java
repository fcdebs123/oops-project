import java.util.ArrayList;
import java.util.HashMap;

public class Manager {
    //private Product[] products;
    private HashMap<Integer,Product> products=new HashMap<>();
    //private int count;

    //public Manager(int capacity) {
        //ArrayList<Integer>capacity=new ArrayList<>();
        //products = new Product[capacity];
        //products.add(capacity);
        //count = 0;

   // }

    public void addProduct(Product p){
        products.put(p.getProductId(), p);
    }

    public void showCart() {
        for (Product p : products.values()) {
            p.display();
        }
    }
        /*for(int i=0;i< products.size();i++){
            products.get(i).display();
        }
    }*/
    public Product findProductById(int id){
        return products.get(id);
    }
    public double calculateTotal(){
        double total=0;
        for(Product p: products.values()){
            total=total+p.applyDiscount(10);
        }
        return total;
    }
}
