package ec.cat.bl_product_service.product.infrastructure.persistence;

import ec.cat.bl_product_service.product.domain.*;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class DatabaseProductCatalog implements ProductCatalog {

    private final ProductJpaRepository repository;

    public DatabaseProductCatalog(ProductJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<Product> findById(ProductId id) {
        return repository.findById(id.value()).map(this::toProduct);
    }

    @Override
    public void save(Product product) {
        repository.save(toEntity(product));
    }

    @Override
    public void delete(ProductId id){
        repository.deleteById(id.value());
    }

    @Override
    public List<Product> findAll(){
        return repository.findAll().stream()
                .map(this::toProduct)
                .toList();
    }

    private ProductEntity toEntity(Product product) {
        return new ProductEntity(
                product.id().value(),
                product.name().value(),
                product.description().value(),
                product.price().value(),
                product.stock().value()
        );
    }

    private Product toProduct(ProductEntity entity) {
        return new Product(
                new ProductId(entity.getId()),
                new Name(entity.getName()),
                new Description(entity.getDescription()),
                new Price(entity.getPrice()),
                new Stock(entity.getStock())
        );
    }
}