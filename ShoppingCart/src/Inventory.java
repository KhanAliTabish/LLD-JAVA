import java.util.*;

public class Inventory {
    private static Inventory instance;
    private Map<String,Products> products = new HashMap<>();

    public static synchronized Inventory getInstance(){
        if(instance == null){
            instance = new Inventory();
        }
        return instance;
    }

    public void addProduct(Products product){
        products.put(product.getId(), product);
    }

    public Products getProductById(String id){
        return products.get(id);
    }

     public Collection<Products> getAllProducts(){
        return products.values();
    }

    public List<Products> getproductsByCategory(int id){
        List<Products> filtered = new LinkedList<>();
        for(Products p: products.values()){
            if(p.getCategory().getId() == id){
                filtered.add(p);
            }
        }
        return filtered;
    }
}
