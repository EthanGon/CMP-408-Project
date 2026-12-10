package controller;

import model.Product;
import service.ProductService;
import java.util.List;

public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    public String handleCreate(CreateProductRequest request) {

        if (request == null) return "Error: request is null";

        Product product = ProductMapper.toProduct(request);
        Product created = service.create(product);

        return "Created: " + created;
    }

    public String handleGet(String sku) {
        Product p = service.getRequired(sku);
        return "Found: " + p;
    }

    public String handleList() {
        List<Product> products = service.list();

        if (products.isEmpty()) return "No products found.";

        StringBuilder sb = new StringBuilder("Products:\n");

        for (Product p : products) {
            sb.append(" - ").append(p).append("\n");
        }


        return sb.toString();
    }

    public String handleRestock(String sku, int quantityToAdd) {
        Product p = service.restock(sku, quantityToAdd);
        return "Restocked " + quantityToAdd + ". New quantity: " + p.getQuantity();
    }

    public String handlePurchase(String sku, int quantityToBuy) {
        Product p = service.purchase(sku, quantityToBuy);
        return "Purchased " + quantityToBuy + ". Remaining: " + p.getQuantity();
    }

    public String handleDelete(String sku) {
        boolean removed = service.delete(sku);
        return removed ? "Product " + sku + " removed." : "Product " + sku + " not found.";
    }
}