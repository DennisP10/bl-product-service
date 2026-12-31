package ec.cat.bl_product_service.product.application;

import ec.cat.bl_product_service.product.domain.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RegisterProductTest {

    static class FakeCatalog implements ProductCatalog {

        Map<ProductId, Product> saved = new HashMap<>();

        @Override
        public Optional<Product> findById(ProductId id) {
            return Optional.ofNullable(saved.get(id));
        }

        @Override
        public void save(Product product) {
            saved.put(product.id(), product);
        }

        @Override
        public void delete(ProductId id) {
            saved.remove(id);
        }
    }

    @Test
    void createsProductWhenIdDoesNotExist() throws ProductConflictException{
        FakeCatalog catalog = new FakeCatalog();
        RegisterProduct register = new RegisterProduct(catalog);

        Product mouse = new Product(
                new ProductId(UUID.randomUUID()),
                new Name("Mouse"),
                new Description("Mouse inalámbrico"),
                new Price(new BigDecimal("10")),
                new Stock(5)
        );

        RegistrationResult result = register.execute(mouse);

        assertThat(result).isEqualTo(RegistrationResult.CREATED);
        assertThat(catalog.findById(mouse.id())).contains(mouse);
    }

    @Test
    void doesNothingWhenSameProductAlreadyExists() throws ProductConflictException {
        FakeCatalog catalog = new FakeCatalog();
        RegisterProduct register = new RegisterProduct(catalog);

        Product mouse = new Product(
                new ProductId(UUID.randomUUID()),
                new Name("Mouse"),
                new Description("Mouse inalámbrico"),
                new Price(new BigDecimal("10")),
                new Stock(5)
        );

        register.execute(mouse);
        RegistrationResult result = register.execute(mouse);

        assertThat(result).isEqualTo(RegistrationResult.ALREADY_EXISTED);
    }

    @Test
    void rejectsDifferentProductWithSameId() throws ProductConflictException{
        FakeCatalog catalog = new FakeCatalog();
        RegisterProduct register = new RegisterProduct(catalog);

        Product mouse = new Product(
                new ProductId(UUID.randomUUID()),
                new Name("Mouse"),
                new Description("Mouse inalámbrico"),
                new Price(new BigDecimal("10")),
                new Stock(5)
        );

        Product mouse2 = new Product(
                new ProductId(mouse.id().value()),
                new Name("Mouse"),
                new Description("Mouse alámbrico"),
                new Price(new BigDecimal("15")),
                new Stock(5)
        );


        register.execute(mouse);

        assertThatThrownBy(() -> register.execute(mouse2))
                .isInstanceOf(ProductConflictException.class)
                .hasMessage("Ya existe un producto con ese id y otros datos");

        assertThat(catalog.findById(mouse.id())).contains(mouse);
    }

}