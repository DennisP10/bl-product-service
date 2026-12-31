package ec.cat.bl_product_service.product.domain;

import java.util.Optional;

public interface ProductCatalog {
    Optional<Product> findById(ProductId id);

    void save(Product product);

    void delete(ProductId id);
}
