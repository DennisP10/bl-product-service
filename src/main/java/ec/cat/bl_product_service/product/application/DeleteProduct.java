package ec.cat.bl_product_service.product.application;

import ec.cat.bl_product_service.product.domain.ProductCatalog;
import ec.cat.bl_product_service.product.domain.ProductId;
import ec.cat.bl_product_service.product.domain.ProductNotFoundException;
import org.springframework.stereotype.Service;


@Service

public class DeleteProduct {

    private final ProductCatalog catalog;
    private final FindProduct findProduct;

    public DeleteProduct(ProductCatalog catalog,FindProduct findProduct){
        this.catalog = catalog;
        this.findProduct = findProduct;
    }

    public void execute(ProductId id) throws ProductNotFoundException{
        this.findProduct.execute(id);
        catalog.delete(id);
    }
}
