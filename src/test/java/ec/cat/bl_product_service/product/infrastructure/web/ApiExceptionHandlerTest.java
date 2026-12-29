package ec.cat.bl_product_service.product.infrastructure.web;

import ec.cat.bl_product_service.product.domain.InvalidProductException;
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
}