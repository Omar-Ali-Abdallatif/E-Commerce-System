import system.market.goods.ElectronicsProduct;
import system.market.goods.PerishableProduct;
import system.market.types.Product;
import system.user.Cart;
import system.user.CheckoutService;
import system.user.Customer;

import static system.user.CheckoutService.checkout;

public class Main {

    void main(){
        Product cheese = new PerishableProduct("Cheese", 100, 2, false, 200);
        Product biscuits = new PerishableProduct("Biscuits", 150, 50, false, 700);

        Product tv = new ElectronicsProduct("TV", 5000, 5, 15000);
        Product scratchCard = new Product("Mobile Scratch Card", 100, 100);

        Customer customer = new Customer(1000);
// I will update this object
        Cart cart = new Cart(cheese,2);

        cart.add(cheese, 2);
        cart.add(biscuits, 1);

        checkout(customer, cart);
    }
}
