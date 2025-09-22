import java.util.ArrayList;
import java.util.HashMap;

abstract class Product {

    private static final ArrayList<Product> allProducts = new ArrayList<>();
    private static final HashMap<String, Integer> productStock = new HashMap<>();
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public abstract String getDescription();

    public double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }

    public void setPrice(double price) {
        if(price >= 0) {
            this.price = price;
        }
    }

    public void setName(String name) {
        if(name != null && !name.isEmpty()) {
            this.name = name;
        }
    }

    public static ArrayList<Product> getAllProducts() {
        return allProducts;
    }

    public static HashMap<String, Integer> getProductStock() {
        return productStock;
    }


    public static void addProduct(Product product, int stock) {
        if(product != null && stock >= 0) {
            allProducts.add(product);
            productStock.put(product.getName(), stock);
        }
    }


   public static void reduceStock(String productName, int quantity) {
       if (productStock.containsKey(productName)) {
           int currentStock = productStock.get(productName);
           if (currentStock >= quantity) {
               productStock.put(productName, currentStock - quantity);
           }
       }
   }

}