package ec.cat.bl_product_service.product.application;

import ec.cat.bl_product_service.product.domain.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.assertj.core.api.Assertions.*;

class UpdateProductTest {
    @Test
    public void updatesProductWhenItExists() throws ProductNotFoundException{
        FakeCatalog catalog = new FakeCatalog();
        UpdateProduct update = new UpdateProduct(catalog, new FindProduct(catalog));

        Product mouse = new Product(
                new ProductId(UUID.randomUUID()),
                new Name("Mouse"),
                new Description("Mouse inalámbrico"),
                new Price(new BigDecimal("10")),
                new Stock(5)
        );
        Product mouse2 = new Product(
                new ProductId(mouse.id().value()),
                new Name("Mouses"),
                new Description("Mouse alámbrico"),
                new Price(new BigDecimal("15")),
                new Stock(5)
        );
        catalog.save(mouse);

        update.execute(mouse2);

        assertThat(catalog.findById(mouse.id()).get()).isEqualTo(mouse2);
    }

    @Test
    public void failsWhenProductDoesNotExist() throws ProductNotFoundException{
        FakeCatalog catalog = new FakeCatalog();
        UpdateProduct update = new UpdateProduct(catalog, new FindProduct(catalog));

        Product mouse = new Product(
                new ProductId(UUID.randomUUID()),
                new Name("Mouse"),
                new Description("Mouse inalámbrico"),
                new Price(new BigDecimal("10")),
                new Stock(5)
        );
        Product mouse2 = new Product(
                new ProductId(UUID.randomUUID()),
                new Name("Mouse"),
                new Description("Mouse inalámbrico"),
                new Price(new BigDecimal("10")),
                new Stock(8)
        );

        catalog.save(mouse);

        assertThatThrownBy(() -> update.execute(mouse2))
                .isInstanceOf(ProductNotFoundException.class);
    }
}