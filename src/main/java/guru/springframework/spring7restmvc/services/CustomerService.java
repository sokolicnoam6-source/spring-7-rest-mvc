package guru.springframework.spring7restmvc.services;

import guru.springframework.spring7restmvc.model.CustomerDTO;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CustomerService {
    List<CustomerDTO> listCustomer();

    Optional<CustomerDTO> getCustomerById(UUID id);

    CustomerDTO addNewCustomer(CustomerDTO customer);

    void updateCustomer(CustomerDTO customer, UUID customerId);

    void deleteCustomerById(UUID customerId);

    void patchCustomerServiceById(UUID customerId, CustomerDTO customer);
}
