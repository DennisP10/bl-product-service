package ec.cat.bl_product_service.product.infrastructure.web;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(properties = "spring.datasource.url=jdbc:h2:mem:controller-test")
@AutoConfigureMockMvc
@Transactional
class ProductControllerTest {

    static final String URL = "/products/3f6c2a8e-6d1b-4c2e-9a77-1b2c3d4e5f60";

    static final String MOUSE = """
            {
              "id": "3f6c2a8e-6d1b-4c2e-9a77-1b2c3d4e5f60",
              "nombre": "Mouse",
              "descripcion": "Mouse inalámbrico",
              "precio": 10,
              "stock": 5
            }
            """;

    @Autowired
    MockMvc http;

    @Test
    void createsProduct() throws Exception {
        http.perform(post("/products").contentType(MediaType.APPLICATION_JSON).content(MOUSE))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", URL))
                .andExpect(jsonPath("$.nombre").value("Mouse"));
    }

    @Test
    void rejectsProductWithoutStock() throws Exception {
        String withoutStock = MOUSE.replace("\"stock\": 5", "\"stock\": null");

        http.perform(post("/products").contentType(MediaType.APPLICATION_JSON).content(withoutStock))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("El campo 'stock' es obligatorio"));
    }

    @Test
    void respondsNotFoundWhenProductDoesNotExist() throws Exception {
        http.perform(get(URL))
                .andExpect(status().isNotFound());
    }

    @Test
    void deletesProduct() throws Exception {
        http.perform(post("/products").contentType(MediaType.APPLICATION_JSON).content(MOUSE));

        http.perform(delete(URL))
                .andExpect(status().isNoContent());

        http.perform(get(URL))
                .andExpect(status().isNotFound());
    }

    @Test
    void respondsOkWhenSameProductIsCreatedTwice() throws Exception {
        http.perform(post("/products").contentType(MediaType.APPLICATION_JSON).content(MOUSE));

        http.perform(post("/products").contentType(MediaType.APPLICATION_JSON).content(MOUSE))
                .andExpect(status().isOk());
    }

    @Test
    void respondsConflictWhenIdExistsWithOtherData() throws Exception {
        http.perform(post("/products").contentType(MediaType.APPLICATION_JSON).content(MOUSE));

        String otherPrice = MOUSE.replace("\"precio\": 10", "\"precio\": 15");

        http.perform(post("/products").contentType(MediaType.APPLICATION_JSON).content(otherPrice))
                .andExpect(status().isConflict());
    }

    @Test
    void updatesProduct() throws Exception {
        http.perform(post("/products").contentType(MediaType.APPLICATION_JSON).content(MOUSE));

        String otherStock = MOUSE.replace("\"stock\": 5", "\"stock\": 8");

        http.perform(put(URL).contentType(MediaType.APPLICATION_JSON).content(otherStock))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.stock").value(8));
    }

    @Test
    void respondsNotFoundWhenIdIsNotUuid() throws Exception {
        http.perform(get("/products/abc"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("No existe un producto con ese id"));
    }

    @Test
    void rejectsStockWithDecimals() throws Exception {
        String decimalStock = MOUSE.replace("\"stock\": 5", "\"stock\": 2.5");

        http.perform(post("/products").contentType(MediaType.APPLICATION_JSON).content(decimalStock))
                .andExpect(status().isBadRequest());
    }
}