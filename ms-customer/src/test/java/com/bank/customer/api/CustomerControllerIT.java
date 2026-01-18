package com.bank.customer.api;

import com.bank.customer.MsCustomerApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = MsCustomerApplication.class)
@AutoConfigureMockMvc
class CustomerControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldCreateCustomer() throws Exception {

        String json = """
            {
              "nombre": "Jose Lema",
              "genero": "M",
              "edad": 30,
              "identificacion": "1712345678",
              "direccion": "Otavalo sn y principal",
              "telefono": "098254785",
              "contrasena": "1234",
              "estado": true
            }
            """;

        mockMvc.perform(
                post("/api/clientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json)
        ).andExpect(status().isCreated());
    }
}
