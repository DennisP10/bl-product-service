package ec.cat.bl_product_service.product.application;

import ec.cat.bl_product_service.product.domain.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class FindProductTest {

    @Test
    void returnsProductWhenItExists() throws ProductNotFoundException {
        FakeCatalog catalog = new FakeCatalog();
        FindProduct find = new FindProduct(catalog);

        Product mouse = new Product(
                new ProductId(UUID.randomUUID()),
                new Name("Mouse"),
                new Description("Mouse inalámbrico"),
                new Price(new BigDecimal("10")),
                new Stock(5)
        );
        catalog.save(mouse);

        assertThat(find.execute(mouse.id())).isEqualTo(mouse);
    }

    @Test
    void failsWhenProductDoesNotExist() {
        FindProduct find = new FindProduct(new FakeCatalog());

        assertThatThrownBy(() -> find.execute(new ProductId(UUID.randomUUID())))
                .isInstanceOf(ProductNotFoundException.class);
    }
}