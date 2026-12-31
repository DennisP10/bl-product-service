package ec.cat.bl_product_service.product.application;

import ec.cat.bl_product_service.product.domain.Product;
import ec.cat.bl_product_service.product.domain.ProductCatalog;
import ec.cat.bl_product_service.product.domain.ProductNotFoundException;
import org.springframework.stereotype.Service;


@Service
public class UpdateProduct {
    private final ProductCatalog catalog;
    private final FindProduct find;

    public UpdateProduct(ProductCatalog catalog, FindProduct find){
        this.catalog = catalog;
        this.find = find;
    }

    public void execute(Product product) throws ProductNotFoundException {
        find.execute(product.id());
        catalog.save(product);
    }
}
