package ec.cat.bl_product_service.product.infrastructure.persistence;

import ec.cat.bl_product_service.product.domain.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.context.annotation.Import;

import java.math.BigDecimal;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Import(DatabaseProductCatalog.class)
class DatabaseProductCatalogTest {

    @Autowired
    DatabaseProductCatalog catalog;

    @Autowired
    TestEntityManager database;

    @Test
    void findsTheSameProductThatWasSaved() {
        Product mouse = new Product(
                new ProductId(UUID.randomUUID()),
                new Name("Mouse"),
                new Description("Mouse inalámbrico"),
                new Price(new BigDecimal("10")),
                new Stock(5)
        );

        catalog.save(mouse);
        database.flush();
        database.clear();

        assertThat(catalog.findById(mouse.id())).contains(mouse);
    }

    @Test
    void doesNotFindDeletedProduct() {
        Product mouse = new Product(
                new ProductId(UUID.randomUUID()),
                new Name("Mouse"),
                new Description("Mouse inalámbrico"),
                new Price(new BigDecimal("10")),
                new Stock(5)
        );

        catalog.save(mouse);
        database.flush();
        database.clear();

        catalog.delete(mouse.id());

        assertThat(catalog.findById(mouse.id())).isEmpty();
    }
}