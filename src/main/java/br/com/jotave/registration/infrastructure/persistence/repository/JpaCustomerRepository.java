package br.com.jotave.registration.infrastructure.persistence.repository;

import br.com.jotave.registration.domain.Customer;
import br.com.jotave.registration.domain.CustomerId;
import br.com.jotave.registration.domain.CustomerRepository;
import br.com.jotave.registration.infrastructure.persistence.entity.CustomerEntity;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

@Repository
public class JpaCustomerRepository implements CustomerRepository {

    private final CustomerEntityRepository repository;

    public JpaCustomerRepository(CustomerEntityRepository repository) {
        this.repository = repository;
    }

    @Override
    public Customer save(Customer customer) {
        var entity = mapperEntity(customer);
        repository.save(entity);
        return customer;
    }

    @Override
    public List<Customer> findAll() {
        var iterable = repository.findAll();
        return StreamSupport.stream(iterable.spliterator(), false)
                .map(JpaCustomerRepository::mapperDomain).toList();
    }

    private static CustomerEntity mapperEntity(Customer customer){
        var entity = new CustomerEntity();

        entity.setId(customer.getId().customerId());
        entity.setFirstName(customer.getName());
        entity.setEmail(customer.getEmail());

        return entity;
    }

    public static Customer mapperDomain(CustomerEntity customerEntity){
        var fullName = Optional.ofNullable(customerEntity.getLastName())
                .map(lastName -> customerEntity.getFirstName() + " " + lastName)
                .orElseGet(customerEntity::getFirstName);

        return new Customer(new CustomerId(customerEntity.getId()), customerEntity.getFirstName(), customerEntity.getEmail());
    }
}

