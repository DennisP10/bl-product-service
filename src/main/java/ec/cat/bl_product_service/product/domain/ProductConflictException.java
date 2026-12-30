package ec.cat.bl_product_service.product.domain;

public class ProductConflictException extends Exception {
    public ProductConflictException(String message) {
        super(message);
    }
}
