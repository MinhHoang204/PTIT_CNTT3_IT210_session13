package ra.edu.service;

import ra.edu.model.entity.Product;

import java.util.List;

public interface ProductService {
    List<Product> getProducts();
    boolean insertProduct(Product product);
    List<Product> getProductsByName(String proName);
}
