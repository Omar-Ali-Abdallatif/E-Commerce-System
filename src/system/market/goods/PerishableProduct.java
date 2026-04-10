package system.market.goods;

import system.market.types.ExpirableService;
import system.market.types.Product;
import system.market.types.ShippableService;

public class PerishableProduct extends Product implements ShippableService, ExpirableService {

    private boolean expiredDate;
    private double weight;

    public PerishableProduct(String name, double price, int quantity, boolean expiredDate, double weight) {
        super(name, price, quantity);
        this.expiredDate = expiredDate;
        this.weight = weight;
    }

    @Override
    public Boolean isExpired() {
        return expiredDate;
    }

    @Override
    public double getWeight() {
        return weight;
    }
}
