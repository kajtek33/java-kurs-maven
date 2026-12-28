package pl.kurs.kajtek.warehouse;

import pl.kurs.kajtek.warehouse.api.Product;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class ProductLoader {
    public static List<Product> load() {
        InputStream in = ProductLoader.class.getClassLoader().getResourceAsStream("data/sample-data.csv");

        if (in == null) {
            throw new IllegalStateException("NIE ZNALEZIONO PLIKU");
        }

        List<Product> products = new ArrayList<>();

        try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
            bufferedReader.readLine();
            String line;

            while ((line = bufferedReader.readLine()) != null) {
                String[] parts = line.split(";");
                products.add(new Product(parts[0], new BigDecimal(parts[1])));
            }
        } catch (IOException e) {
            throw new IllegalStateException("BŁĄD ODCZYTU PLIKU", e);
        }
        return products;
    }
}
