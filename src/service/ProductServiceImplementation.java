package service;

import dao.ProductDao;
import model.Product;
import java.util.List;

public class ProductServiceImplementation implements ProductService {
    private final ProductDao dao;

    public ProductServiceImplementation(ProductDao dao) {
        this.dao = dao;
    }

    @Override
    public Product create(Product product) {
        validateProduct(product);

        if (dao.findBySku(product.getSku()).isPresent()) {
            throw new IllegalArgumentException("SKU already exists: " + product.getSku());
        }

        return dao.save(product);
    }

    @Override
    public Product getRequired(String sku) {
        return dao.findBySku(sku).orElseThrow(() -> new IllegalArgumentException("Product not found: " + sku));
    }

    @Override
    public List<Product> list() {
        return dao.findAll();
    }

    @Override
    public Product restock(String sku, int quantityToAdd) {
        if (quantityToAdd <= 0) {
            throw new IllegalArgumentException("Restock quantity must be greater than zero");
        }
        Product p = getRequired(sku);
        p.setQuantity(p.getQuantity() + quantityToAdd);
        return dao.save(p);
    }

    @Override
    public Product purchase(String sku, int quantityToBuy) {
        if (quantityToBuy <= 0) {
            throw new IllegalArgumentException("Purchase quantity must be greater than zero");

        }
        Product p = getRequired(sku);

        if (quantityToBuy > p.getQuantity()) {
            throw new IllegalStateException("Insufficient stock. Available: " + p.getQuantity());
        }

        p.setQuantity(p.getQuantity() - quantityToBuy);

        return dao.save(p);
    }

    @Override
    public boolean delete(String sku) {
        return dao.deleteBySku(sku);
    }

    private void validateProduct(Product p) {
        if (p == null) throw new IllegalArgumentException("Product is null");

        if (p.getSku() == null || p.getSku().isBlank())
            throw new IllegalArgumentException("SKU must not be blank");
        if (p.getName() == null || p.getName().isBlank())
            throw new IllegalArgumentException("Name must not be blank");
        if (p.getPrice() == null || p.getPrice() <= 0)
            throw new IllegalArgumentException("Price must be greater than zero");
        if (p.getQuantity() < 0)
            throw new IllegalArgumentException("Quantity must be zero or greater");
    }
}