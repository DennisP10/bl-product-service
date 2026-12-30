package ec.cat.bl_product_service.product.infrastructure.web;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockFilterChain;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;

import static org.assertj.core.api.Assertions.assertThat;

class ResponseDelayFilterTest {

    @Test
    void delaysProductRequests() throws Exception {
        long elapsed = measure("/products");

        assertThat(elapsed).isGreaterThanOrEqualTo(290);
    }

    @Test
    void doesNotDelayOtherRequests() throws Exception {
        long elapsed = measure("/h2-console");

        assertThat(elapsed).isLessThan(290);
    }

    private long measure(String path) throws Exception {
        ResponseDelayFilter filter = new ResponseDelayFilter(300);
        MockHttpServletRequest request = new MockHttpServletRequest("GET", path);

        long start = System.currentTimeMillis();
        filter.doFilter(request, new MockHttpServletResponse(), new MockFilterChain());
        return System.currentTimeMillis() - start;
    }
}