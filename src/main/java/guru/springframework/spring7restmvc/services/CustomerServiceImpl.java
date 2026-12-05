package guru.springframework.spring7restmvc.services;

import guru.springframework.spring7restmvc.model.Beer;
import guru.springframework.spring7restmvc.model.Customer;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class CustomerServiceImpl implements CustomerService {

    private Map<UUID, Customer> customerMap;

    public CustomerServiceImpl() {
        this.customerMap = new HashMap<>();

        Customer customer1 = Customer.builder()
                .customerName("amit")
                .createdDate(String.valueOf(LocalDateTime.now()))
                .lastModifiedDate(String.valueOf(LocalDateTime.now()))
                .id(UUID.randomUUID())
                .version(0)
                .build();

        Customer customer2 = Customer.builder()
                .customerName("omar")
                .createdDate(String.valueOf(LocalDateTime.now()))
                .lastModifiedDate(String.valueOf(LocalDateTime.now()))
                .id(UUID.randomUUID())
                .version(0)
                .build();

        customerMap.put(customer1.getId(), customer1);
        customerMap.put(customer2.getId(), customer2);
    }

    @Override
    public List<Customer> listCustomer() {
        return new ArrayList<>(customerMap.values());
    }

    @Override
    public Customer getCustomerById(UUID id) {
        return customerMap.get(id);
    }

    @Override
    public Customer addNewCustomer(Customer customer) {

        Customer savedCustomer = Customer.builder()
                .customerName(customer.getCustomerName())
                .id(UUID.randomUUID())
                .version(0)
                .createdDate(String.valueOf(LocalDateTime.now()))
                .lastModifiedDate(String.valueOf(LocalDateTime.now()))
                .build();

        customerMap.put(savedCustomer.getId(), savedCustomer);

        return savedCustomer;
    }

    @Override
    public void updateCustomer(Customer customer, UUID customerId) {
        Customer existingCustomer = customerMap.get(customerId);
        existingCustomer.setCustomerName(customer.getCustomerName());
        customerMap.put(customerId, existingCustomer);

    }

    @Override
    public void deleteCustomerById(UUID customerId) {
        customerMap.remove(customerId);
    }

    @Override
    public void patchCustomerServiceById(UUID customerId, Customer customer) {
        Customer existing = customerMap.get(customerId);

        if (StringUtils.hasText(customer.getCustomerName())) {
            existing.setCustomerName(customer.getCustomerName());
        }

    }
}
