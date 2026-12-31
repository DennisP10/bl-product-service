package ec.cat.bl_product_service.product.infrastructure.web;

import ec.cat.bl_product_service.product.domain.*;

import java.math.BigDecimal;
import java.util.UUID;

public record ProductRequest(
        UUID id,
        String nombre,
        String descripcion,
        BigDecimal precio,
        Integer stock
) {

    public Product toProduct() {
        return toProduct(id);
    }

    public Product toProduct(UUID productId) {
        if (stock == null) {
            throw new InvalidProductException("El campo 'stock' es obligatorio");
        }

        return new Product(
                new ProductId(productId),
                new Name(nombre),
                new Description(descripcion),
                new Price(precio),
                new Stock(stock)
        );
    }
}