package ec.cat.bl_product_service.product.application;

import ec.cat.bl_product_service.product.domain.*;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service

public class FindProduct {

    private final ProductCatalog catalog;

    public FindProduct(ProductCatalog catalog) {
        this.catalog = catalog;
    }

    public Product execute(ProductId id) throws ProductNotFoundException {
        Optional<Product> existing = catalog.findById(id);

        if(existing.isEmpty()){
            throw new ProductNotFoundException("No existe un producto con ese id");
        }

        return existing.get();
    }
}