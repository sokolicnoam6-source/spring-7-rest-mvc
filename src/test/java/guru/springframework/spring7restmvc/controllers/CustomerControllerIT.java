package guru.springframework.spring7restmvc.controllers;

import guru.springframework.spring7restmvc.entities.Customer;
import guru.springframework.spring7restmvc.model.CustomerDTO;
import guru.springframework.spring7restmvc.repositories.CustomerRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;


@SpringBootTest
class CustomerControllerIT {
    @Autowired
    CustomerRepository customerRepository;

    @Autowired
    CustomerController customerController;

    @Rollback
    @Transactional
    @Test
    void testListCustomerIsEmpty() {
        customerRepository.deleteAll();
        List<CustomerDTO> dotos = customerController.listCustomer();

        assertThat(dotos.isEmpty()).isTrue();
    }

    @Test
    void testCustomerByIdNotFound() {
        assertThrows(NotFoundException.class, () -> {
            customerController.getCustomerById(UUID.randomUUID());
        });
    }

    @Test
    void listCustomer() {
        List<CustomerDTO> dotos = customerController.listCustomer();

        assertThat(dotos.size()).isEqualTo(2);
    }
    @Test
    void getCustomerById() {
        Customer customer = customerRepository.findAll().get(0);
        assertThat(customer.getId()).isNotNull();
    }
}