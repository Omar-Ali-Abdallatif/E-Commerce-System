package system.user;

import system.market.types.Product;

import java.util.ArrayList;

public class Cart {
    private final Product product;
    private final int quantity;
    private final ArrayList<Cart> items = new ArrayList<>();

    public Cart(Product product, int quantity){
        this.product = product;
        this.quantity = quantity;
    }


    public void add(Product product, int quantity){
        if (quantity<=0){
            throw new IllegalArgumentException("Quantity must be positive.");
        }
        items.add(new Cart(product,quantity));
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public ArrayList<Cart> getItems() {
        return items;
    }

    public boolean isEmpty(){
        return items.isEmpty();
    }

}
