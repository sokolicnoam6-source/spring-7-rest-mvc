package guru.springframework.spring7restmvc.services;

import guru.springframework.spring7restmvc.model.CustomerDTO;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CustomerService {
    List<CustomerDTO> listCustomer();

    Optional<CustomerDTO> getCustomerById(UUID id);

    CustomerDTO addNewCustomer(CustomerDTO customer);

    Optional<CustomerDTO> updateCustomer(CustomerDTO customer, UUID customerId);

    boolean deleteCustomerById(UUID customerId);

    Optional<CustomerDTO> patchCustomerServiceById(UUID customerId, CustomerDTO customer);
}
