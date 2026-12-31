package ec.cat.bl_product_service.product.infrastructure.web;

import ec.cat.bl_product_service.product.domain.Product;

import java.math.BigDecimal;
import java.util.UUID;

public record ProductResponse(
        UUID id,
        String nombre,
        String descripcion,
        BigDecimal precio,
        Integer stock
) {

    public static ProductResponse from(Product product) {
        String descripcion = product.description().value();

        if (descripcion.isEmpty()) {
            descripcion = null;
        }

        return new ProductResponse(
                product.id().value(),
                product.name().value(),
                descripcion,
                product.price().value(),
                product.stock().value()
        );
    }
}