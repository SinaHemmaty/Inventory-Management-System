package model;

import java.util.ArrayList;
import java.util.List;

public class Inventory {

    private final List<Product> products;
    public Inventory() {
        this.products = new ArrayList<>();
    }

    public void addProduct(Product product) {

        if (product == null) {
            throw new IllegalArgumentException("Product can not be null");
        }

        if ( product .getName() == null || product.getName().isEmpty()){
            throw new IllegalArgumentException("Product name can not be empty");
        }

        if (findProductById(product.getId()) != null) {
            throw new IllegalArgumentException("ID already exists.");
        }

            products.add(product);

    }
    public void removeProduct(int id) {
        Product product = findProductById(id);
        if (product != null) {
            products.remove(product);
        }
    }
    public boolean updateProduct(int id, String name, double price, int quantity) {

        if (name == null || name.trim().isEmpty()){
            throw new IllegalArgumentException("product name can not be empty");
        }

        if(price < 0){
            throw new IllegalArgumentException("Product price can not be negative");
        }

        if(quantity < 0){
            throw new IllegalArgumentException("Product quantity can not be negative");
        }

        for (Product p : products) {
            if (p.getId() == id) {
                p.setName(name);
                p.setPrice(price);
                p.setQuantity(quantity);
                return true;
            }
        }
        return false;
    }

    public Product findProductById(int id){
          for(Product p : products){
            if(p.getId() == id){
                return p;
            }
        }
        return null;
    }

    public List<Product> getAllProduct(){
        return new ArrayList<>(products);
    }

}
