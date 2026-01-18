package com.bank.customer.service;

import com.bank.customer.api.dto.CustomerRequest;
import com.bank.customer.api.dto.CustomerResponse;
import com.bank.customer.domain.Customer;
import com.bank.customer.events.KafkaCustomerEventPublisher;
import com.bank.customer.repo.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock
    private CustomerRepository repository;

    @Mock
    private KafkaCustomerEventPublisher publisher;

    @InjectMocks
    private CustomerService service;

    @Test
    void shouldCreateCustomerSuccessfully() {

        // GIVEN
        CustomerRequest request = new CustomerRequest();
        request.setNombre("Jose Lema");
        request.setGenero("M");
        request.setEdad(30);
        request.setIdentificacion("1712345678");
        request.setDireccion("Otavalo sn y principal");
        request.setTelefono("098254785");
        request.setContrasena("1234");
        request.setEstado(true);

        Customer saved = new Customer();
        saved.setId(1L);
        saved.setNombre("Jose Lema");

        when(repository.save(any(Customer.class))).thenReturn(saved);

        doNothing().when(publisher).publishUpsert(any());

        // WHEN
        CustomerResponse response = service.create(request);

        // THEN
        assertNotNull(response);
        assertEquals("Jose Lema", response.getNombre());
    }
}
