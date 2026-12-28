package pl.kurs.kajtek.warehouse;

import pl.kurs.kajtek.warehouse.api.Product;
import pl.kurs.kajtek.warehouse.api.ProductService;
import pl.kurs.kajtek.warehouse.core.ProductServiceImpl;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("WAREHOUSE APP STARTED");

        ProductService service = new ProductServiceImpl();

        List<Product> products = ProductLoader.load();

        for (Product product : products) {
            System.out.println(service.describe(product));
        }
    }
}
