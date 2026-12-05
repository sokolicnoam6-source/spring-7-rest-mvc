package guru.springframework.spring7restmvc.services;

import guru.springframework.spring7restmvc.model.Customer;

import java.util.List;
import java.util.UUID;

public interface CustomerService {
    List<Customer> listCustomer();

    Customer getCustomerById(UUID id);

    Customer addNewCustomer(Customer customer);

    void updateCustomer(Customer customer, UUID customerId);

    void deleteCustomerById(UUID customerId);

    void patchCustomerServiceById(UUID customerId, Customer customer);
}
