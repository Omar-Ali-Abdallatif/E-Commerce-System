package system.user;

import system.market.types.ExpirableService;
import system.market.types.Product;
import system.market.types.ShippableService;

import java.util.ArrayList;

public class CheckoutService {

    public static void checkout(Customer customer, Cart cart){

        if (cart.isEmpty()){
            throw new IllegalArgumentException("Checkout failed: Your Cart is empty.");
        }
//      Part of Product
        double subtotal = 0;
        double totalWeight = 0;
        ArrayList<Cart> shippableItems = new ArrayList<>();

        for (Cart item : cart.getItems()){
            Product product = item.getProduct();
            int requestedQuantity = item.getQuantity();

            if (product.getQuantity() < requestedQuantity){
                throw new IllegalArgumentException("Checkout failed: Because " + product.getName() + " is out of stock.");
            }

            if (product instanceof ExpirableService &&  ((ExpirableService) product).isExpired()){
                throw new RuntimeException("Checkout failed: Because " + product.getName() + " has expired.");
            }

            subtotal += product.getPrice() * requestedQuantity;

            if (product instanceof ShippableService){
                shippableItems.add(item);
                totalWeight += ((ShippableService) product).getWeight() * requestedQuantity;
            }
        }

        double shippingFees = shippableItems.isEmpty() ? 0 : 30;
        double totalAmount = subtotal + shippingFees;


//        Part of Customer
        if (customer.getBalance() < totalAmount){
            throw new IllegalArgumentException("Checkout failed: Because Insufficient balance.");
        }
        customer.pay(totalAmount);

        for (Cart item : cart.getItems()) {
            item.getProduct().reduceQuantity(item.getQuantity());
        }

        if (!shippableItems.isEmpty()) {
            System.out.println("** Shipment notice **");
            for (Cart item : shippableItems) {
                ShippableService shippable = (ShippableService) item.getProduct();
                double itemTotalWeight = shippable.getWeight() * item.getQuantity();
                System.out.println(item.getQuantity() + "x " + shippable.getName() + " " + formatWeight(itemTotalWeight));
            }
            System.out.println("Total package weight " + formatWeight(totalWeight));
        }

        System.out.println();

        System.out.println("** Checkout receipt **");
        for (Cart item : cart.getItems()) {
            System.out.println(item.getQuantity() + "x " + item.getProduct().getName() + " " + (int)(item.getProduct().getPrice() * item.getQuantity()));
        }
        System.out.println("----------------------");
        System.out.println("Subtotal " + (int) subtotal);
        System.out.println("Shipping " + (int) shippingFees);
        System.out.println("Amount " + (int) totalAmount);
    }


    private static String formatWeight(double weightInKg) {
        if (weightInKg < 1000) {
            return (weightInKg)  + "g";
        } else {
            return weightInKg/1000 + "Kg";
        }
    }

}
