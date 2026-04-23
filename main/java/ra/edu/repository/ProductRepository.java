package ra.edu.repository;

import ra.edu.model.entity.Product;

import java.util.List;

public interface ProductRepository {
    List<Product> findAll();
    boolean saveProduct(Product product);
    List<Product> findAllByName(String proName);
}
