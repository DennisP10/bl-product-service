package ec.cat.bl_product_service.product.application;

import ec.cat.bl_product_service.product.domain.Product;
import ec.cat.bl_product_service.product.domain.ProductCatalog;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class ListProducts {

    private final ProductCatalog catalog;

    public ListProducts(ProductCatalog catalog){
        this.catalog = catalog;
    }

    public List<Product> execute(){
        return catalog.findAll();
    }
}
