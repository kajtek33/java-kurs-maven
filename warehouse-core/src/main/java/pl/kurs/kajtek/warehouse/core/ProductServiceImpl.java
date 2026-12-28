package pl.kurs.kajtek.warehouse.core;

import pl.kurs.kajtek.warehouse.api.Product;
import pl.kurs.kajtek.warehouse.api.ProductService;

public class ProductServiceImpl implements ProductService {
    @Override
    public String describe(Product product) {
        return "NAZWA: " + product.name() + ", " + "CENA: " + product.price();
    }
}
