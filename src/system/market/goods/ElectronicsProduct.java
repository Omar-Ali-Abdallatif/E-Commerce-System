package system.market.goods;

import system.market.types.Product;
import system.market.types.ShippableService;

public class ElectronicsProduct extends Product implements ShippableService {

    private double weight;

    public ElectronicsProduct(String name, double price, int quantity, double weight) {
        super(name, price, quantity);
        this.weight = weight;
    }

    @Override
    public double getWeight() {
        return weight;
    }
}
