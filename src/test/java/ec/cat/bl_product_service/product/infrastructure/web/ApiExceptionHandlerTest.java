package ec.cat.bl_product_service.product.infrastructure.web;

import ec.cat.bl_product_service.product.domain.InvalidProductException;
import ec.cat.bl_product_service.product.domain.ProductConflictException;
import ec.cat.bl_product_service.product.domain.ProductNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;
import static org.assertj.core.api.Assertions.assertThat;

class ApiExceptionHandlerTest {
    @Test
    void respondsBadRequestWhenProductIsInvalid() {
        ApiExceptionHandler handler = new ApiExceptionHandler();
        InvalidProductException exception = new InvalidProductException("mensaje de prueba");
        MockHttpServletRequest request = new MockHttpServletRequest("POST", "/products");

        ResponseEntity<ErrorResponse> response = handler.handleInvalidProduct(exception, request);

        ErrorResponse body = response.getBody();

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(body.status()).isEqualTo(400);
        assertThat(body.error()).isEqualTo("Bad Request");
        assertThat(body.message()).isEqualTo("mensaje de prueba");
        assertThat(body.path()).isEqualTo("/products");
    }

    @Test
    void respondsNotFoundWhenProductDoesNotExist(){
        ApiExceptionHandler handler = new ApiExceptionHandler();
        ProductNotFoundException exception = new ProductNotFoundException("mensaje de prueba");
        MockHttpServletRequest request = new MockHttpServletRequest("GET", "/products");

        ResponseEntity<ErrorResponse> response = handler.handleProductNotFound(exception, request);
        ErrorResponse body = response.getBody();

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(body.status()).isEqualTo(404);
        assertThat(body.error()).isEqualTo("Not Found");
        assertThat(body.message()).isEqualTo("mensaje de prueba");
        assertThat(body.path()).isEqualTo("/products");
    }

    @Test
    void respondsConflictWhenProductAlreadyExistsWithOtherData(){
        ApiExceptionHandler handler = new ApiExceptionHandler();
        ProductConflictException exception = new ProductConflictException("mensaje de prueba");
        MockHttpServletRequest request = new MockHttpServletRequest("POST", "/products");

        ResponseEntity<ErrorResponse> response = handler.handleProductConflict(exception, request);
        ErrorResponse body = response.getBody();

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CONFLICT);
        assertThat(body.status()).isEqualTo(409);
        assertThat(body.error()).isEqualTo("Conflict");
        assertThat(body.message()).isEqualTo("mensaje de prueba");
        assertThat(body.path()).isEqualTo("/products");
    }
}