package guru.springframework.spring7restmvc.services;

import guru.springframework.spring7restmvc.model.CustomerDTO;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final Map<UUID, CustomerDTO> customerMap;

    public CustomerServiceImpl() {
        this.customerMap = new HashMap<>();

        CustomerDTO customer1 = CustomerDTO.builder()
                .customerName("amit")
                .createdDate(String.valueOf(LocalDateTime.now()))
                .lastModifiedDate(String.valueOf(LocalDateTime.now()))
                .id(UUID.randomUUID())
                .version(0)
                .build();

        CustomerDTO customer2 = CustomerDTO.builder()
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
    public List<CustomerDTO> listCustomer() {
        return new ArrayList<>(customerMap.values());
    }

    @Override
    public Optional<CustomerDTO> getCustomerById(UUID id) {
        return Optional.ofNullable(customerMap.get(id));
    }

    @Override
    public CustomerDTO addNewCustomer(CustomerDTO customer) {
        CustomerDTO savedCustomer = CustomerDTO.builder()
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
    public Optional<CustomerDTO> updateCustomer(CustomerDTO customer, UUID customerId) {
        CustomerDTO existingCustomer = customerMap.get(customerId);
        if (existingCustomer == null) {
            return Optional.empty();
        }

        existingCustomer.setCustomerName(customer.getCustomerName());
        existingCustomer.setLastModifiedDate(String.valueOf(LocalDateTime.now()));
        customerMap.put(customerId, existingCustomer);

        return Optional.of(existingCustomer);
    }

    @Override
    public boolean deleteCustomerById(UUID customerId) {
        return customerMap.remove(customerId) != null;
    }

    @Override
    public Optional<CustomerDTO> patchCustomerServiceById(UUID customerId, CustomerDTO customer) {
        CustomerDTO existing = customerMap.get(customerId);
        if (existing == null) {
            return Optional.empty();
        }

        if (StringUtils.hasText(customer.getCustomerName())) {
            existing.setCustomerName(customer.getCustomerName());
            existing.setLastModifiedDate(String.valueOf(LocalDateTime.now()));
        }

        return Optional.of(existing);
    }
}