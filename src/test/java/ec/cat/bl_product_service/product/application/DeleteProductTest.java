package ec.cat.bl_product_service.product.application;

import ec.cat.bl_product_service.product.domain.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class DeleteProductTest {

    @Test
    void deletesProductWhenItExists() throws ProductNotFoundException {
        FakeCatalog catalog = new FakeCatalog();
        DeleteProduct delete = new DeleteProduct(catalog, new FindProduct(catalog));

        Product mouse = new Product(
                new ProductId(UUID.randomUUID()),
                new Name("Mouse"),
                new Description("Mouse inalámbrico"),
                new Price(new BigDecimal("10")),
                new Stock(5)
        );
        catalog.save(mouse);
        delete.execute(mouse.id());

        assertThatThrownBy(()-> delete.execute(mouse.id()))
                .isInstanceOf(ProductNotFoundException.class);
    }

    @Test
    void failsWhenProductDoesNotExist() {
        FakeCatalog catalog = new FakeCatalog();
        DeleteProduct deleteProduct = new DeleteProduct(catalog, new FindProduct(catalog));

        assertThatThrownBy(() -> deleteProduct.execute(new ProductId(UUID.randomUUID())))
                .isInstanceOf(ProductNotFoundException.class);
    }
}