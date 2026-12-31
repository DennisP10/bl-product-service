package ec.cat.bl_product_service.product.infrastructure.web;

import ec.cat.bl_product_service.product.application.*;
import ec.cat.bl_product_service.product.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final RegisterProduct registerProduct;
    private final ListProducts listProducts;
    private final FindProduct findProduct;
    private final UpdateProduct updateProduct;
    private final DeleteProduct deleteProduct;

    public ProductController(
            RegisterProduct registerProduct,
            ListProducts listProducts,
            FindProduct findProduct,
            UpdateProduct updateProduct,
            DeleteProduct deleteProduct
    ) {
        this.registerProduct = registerProduct;
        this.listProducts = listProducts;
        this.findProduct = findProduct;
        this.updateProduct = updateProduct;
        this.deleteProduct = deleteProduct;
    }

    @PostMapping
    public ResponseEntity<ProductResponse> create(@RequestBody ProductRequest request) throws ProductConflictException {
        Product product = request.toProduct();
        RegistrationResult result = registerProduct.execute(product);
        ProductResponse response = ProductResponse.from(product);

        if (result == RegistrationResult.CREATED) {
            return ResponseEntity.created(URI.create("/products/" + response.id())).body(response);
        }

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public List<ProductResponse> list() {
        return listProducts.execute().stream()
                .map(ProductResponse::from)
                .toList();
    }

    @GetMapping("/{id}")
    public ProductResponse find(@PathVariable UUID id) throws ProductNotFoundException {
        Product product = findProduct.execute(new ProductId(id));
        return ProductResponse.from(product);
    }

    @PutMapping("/{id}")
    public ProductResponse update(@PathVariable UUID id, @RequestBody ProductRequest request) throws ProductNotFoundException {
        Product product = request.toProduct(id);
        updateProduct.execute(product);
        return ProductResponse.from(product);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) throws ProductNotFoundException {
        deleteProduct.execute(new ProductId(id));
        return ResponseEntity.noContent().build();
    }
}