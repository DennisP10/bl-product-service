package ec.cat.bl_product_service.product.application;

import ec.cat.bl_product_service.product.domain.Product;
import ec.cat.bl_product_service.product.domain.ProductCatalog;
import ec.cat.bl_product_service.product.domain.ProductId;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

class FakeCatalog implements ProductCatalog {

    Map<ProductId, Product> saved = new HashMap<>();

    @Override
    public Optional<Product> findById(ProductId id) {
        return Optional.ofNullable(saved.get(id));
    }

    @Override
    public void save(Product product) {
        saved.put(product.id(), product);
    }

    @Override
    public void delete(ProductId id) {
        saved.remove(id);
    }

    @Override
    public List<Product> findAll(){
       return List.copyOf(saved.values());
    }
}
