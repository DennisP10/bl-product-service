package ec.cat.bl_product_service.product.application;

import ec.cat.bl_product_service.product.domain.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class ListProductsTest {


    @Test
    public void listsAllTheProducts(){
        FakeCatalog catalog = new FakeCatalog();
        ListProducts listAll = new ListProducts(catalog);

        Product mouse = new Product(
                new ProductId(UUID.randomUUID()),
                new Name("Mouse"),
                new Description("Mouse inalámbrico"),
                new Price(new BigDecimal("10")),
                new Stock(5)
        );
        Product mouse2 = new Product(
                new ProductId(UUID.randomUUID()),
                new Name("Mouses"),
                new Description("Mouse alámbrico"),
                new Price(new BigDecimal("12")),
                new Stock(5)
        );
        Product mouse3 = new Product(
                new ProductId(UUID.randomUUID()),
                new Name("Mouse"),
                new Description("Mouse "),
                new Price(new BigDecimal("11")),
                new Stock(9)
        );

        catalog.save(mouse);
        catalog.save(mouse2);
        catalog.save(mouse3);

        assertThat(listAll.execute()).contains(mouse, mouse2, mouse3);
    }
}