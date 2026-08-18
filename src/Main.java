// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.

interface  Discountable{
    double applyDiscount(double percent);//any time we can keep discount so we are not sure at the initial phase
                                        //for that reason we keep Discountable interface
}

  class Electronics extends Product{
    public Electronics(String name, double price, int productId){
        super(name,price,productId);
    }

      @Override
      public double applyDiscount(double percent) {
          return getPrice()*(1-percent/100);
      }

      @Override
     public String getCategory() {
         return "Electronics";
     }
 }

 class Clothing extends Product{
    public Clothing(String name, double price, int productId){
        super(name,price,productId);
    }

     @Override
     public double applyDiscount(double percent) {
         return getPrice()*(1-percent/100);
     }

     @Override
     public String getCategory() {
         return "Clothing";
     }
 }

 class Grocery extends Product{
    public Grocery(String name, double price,int productId){
        super(name, price, productId);
    }

     @Override
     public double applyDiscount(double percent) {
         return getPrice()*(1-percent/100);
     }

     @Override
     public String getCategory() {
         return "Groceries";
     }
 }





public class Main {
    public static void main(String[] args) {
        Product[]catlog=new Product[3];
        catlog[0]=new Electronics("Phone",1800,101);
        catlog[1]=new Clothing("jersey",2000,102);
        catlog[2]=new Grocery("Biscuit",300,104);
        for (Product p:catlog){
            p.display();
            //p.getProductId();



        }
        Manager man=new Manager();
        man.addProduct(new Electronics("phone",1800,101));
        man.addProduct(new Clothing("jersey",2000,102));
        man.addProduct(new Electronics("Biscuit",300,104));
        //man.addProduct(new Grocery("Noodles",250,105));
        Product found=man.findProductById(102);
        if (found != null) {
            found.display();
        }else{
            System.out.println("product not found");
        }


        System.out.println("--------cart contents-----------------");

        man.showCart();

        double total=man.calculateTotal();
        System.out.println("Total cart value:"+total);
    }
}