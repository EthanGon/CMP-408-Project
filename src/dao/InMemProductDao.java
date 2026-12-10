package dao;

import model.Product;
import java.util.*;

public class InMemProductDao implements ProductDao {
    // A hashmap helps for quick lookup
    private final Map<String, Product> storage = new HashMap<>();

    @Override
    public Product save(Product product) {
        storage.put(product.getSku(), product); // inserts or replaces
        return product;
    }

    @Override
    public Optional<Product> findBySku(String sku) {
        return Optional.ofNullable(storage.get(sku));
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(storage.values()); // copy, so the map isn't exposed
    }

    @Override
    public boolean deleteBySku(String sku) {
        return storage.remove(sku) != null;
    }
}