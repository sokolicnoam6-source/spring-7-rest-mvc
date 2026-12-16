package guru.springframework.spring7restmvc.controllers;

import guru.springframework.spring7restmvc.entities.Customer;
import guru.springframework.spring7restmvc.mappers.CustomerMapper;
import guru.springframework.spring7restmvc.model.BeerDTO;
import guru.springframework.spring7restmvc.model.CustomerDTO;
import guru.springframework.spring7restmvc.repositories.BeerOrderRepository;
import guru.springframework.spring7restmvc.repositories.CustomerRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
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

    @Autowired
    CustomerMapper customerMapper;

    @Autowired
    BeerOrderRepository beerOrderRepository;

    @Test
    void patchCustomerByIdNotFoundTest() {
        assertThrows(NotFoundException.class, () -> {
            customerController.updateCustomerPatchById(CustomerDTO.builder().build(), UUID.randomUUID());
        });
    }

    @Test
    void patchCustomerByIdTest() {
        Customer customer = customerRepository.findAll().get(0);
        CustomerDTO customerDTO = customerMapper.customerToCustomerDto(customer);
        customerDTO.setId(null);
        customerDTO.setVersion(null);
        final String customerName = "UPDATED";
        customerDTO.setCustomerName(customerName);

        ResponseEntity responseEntity = customerController.updateCustomerPatchById(customerDTO, customer.getId());
        assertThat(responseEntity.getStatusCode()).isEqualTo(HttpStatusCode.valueOf(204));

        Customer updatedCustomer = customerRepository.findById(customer.getId()).orElseThrow();
        assertThat(updatedCustomer.getName()).isEqualTo(customerName);
    }

    @Test
    void deleteCustomerNotFound() {
        assertThrows(NotFoundException.class, () -> {
            customerController.deleteCustomerById(UUID.randomUUID());
        });
    }

    @Rollback
    @Transactional
    @Test
    void deleteCustomerByIdTest() {
        Customer customer = customerRepository.findAll().get(0);

        ResponseEntity responseEntity = customerController.deleteCustomerById(customer.getId());
        assertThat(responseEntity.getStatusCode()).isEqualTo(HttpStatusCode.valueOf(204));
        assertThat(responseEntity.getBody()).isNull();
    }

    @Rollback
    @Transactional
    @Test
    void updateCustomerNotFoundTest() {
        assertThrows(NotFoundException.class, () -> {
            customerController.updateCustomer(CustomerDTO.builder().build(), UUID.randomUUID());
        });
    }

    @Rollback
    @Transactional
    @Test
    void updateCustomerTest() {
        Customer customer = customerRepository.findAll().get(0);
        CustomerDTO customerDTO = customerMapper.customerToCustomerDto(customer);
        customerDTO.setId(null);
        customerDTO.setVersion(null);
        final String customerName = "UPDATED";
        customerDTO.setCustomerName(customerName);

        ResponseEntity responseEntity = customerController.updateCustomer(customerDTO, customer.getId());
        assertThat(responseEntity.getStatusCode()).isEqualTo(HttpStatusCode.valueOf(204));

        Customer updatedCustomer = customerRepository.findById(customer.getId()).orElseThrow();
        assertThat(updatedCustomer.getName()).isEqualTo(customerName);
    }

    @Rollback
    @Transactional
    @Test
    void saveNewCustomerTest() {
        CustomerDTO customerDTO = CustomerDTO.builder()
                .customerName("guru")
                .build();

        ResponseEntity responseEntity = customerController.handelPost(customerDTO);
        assertThat(responseEntity.getStatusCode()).isEqualTo(HttpStatusCode.valueOf(201));
        assertThat(responseEntity.getHeaders().getLocation()).isNotNull();

        String[] location = responseEntity.getHeaders().getLocation().getPath().split("/");
        UUID savedID = UUID.fromString(location[4]);

        assertThat(savedID).isNotNull();
        Customer customer = customerRepository.findById(savedID).get();
        assertThat(customer).isNotNull();
        assertThat(customerDTO.getCustomerName()).isEqualTo("guru");

    }


    @Rollback
    @Transactional
    @Test
    void testListCustomerIsEmpty() {
        beerOrderRepository.deleteAll();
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