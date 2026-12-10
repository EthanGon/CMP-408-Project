package controller;

import model.Product;

public class ProductMapper {
    public static Product toProduct(CreateProductRequest r) {
        return new Product(r.getSku(), r.getName(), r.getPrice(), r.getQuantity());
    }
}