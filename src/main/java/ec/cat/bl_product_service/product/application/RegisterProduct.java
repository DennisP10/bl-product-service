package ec.cat.bl_product_service.product.application;

import ec.cat.bl_product_service.product.domain.Product;
import ec.cat.bl_product_service.product.domain.ProductCatalog;
import ec.cat.bl_product_service.product.domain.ProductConflictException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service

public class RegisterProduct {

    private final ProductCatalog catalog;

    public RegisterProduct(ProductCatalog catalog) {
        this.catalog = catalog;
    }

    public RegistrationResult execute(Product product) throws ProductConflictException {
        Optional<Product> existing = catalog.findById(product.id());

        if (existing.isEmpty()) {
            catalog.save(product);
            return RegistrationResult.CREATED;
        }

        if (existing.get().equals(product)) {
            return RegistrationResult.ALREADY_EXISTED;
        }

        throw new ProductConflictException("Ya existe un producto con ese id y otros datos");
    }
}