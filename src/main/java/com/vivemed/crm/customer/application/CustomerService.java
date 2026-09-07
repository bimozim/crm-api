package com.vivemed.crm.customer.application;

import com.vivemed.crm.common.exception.DuplicateResourceException;
import com.vivemed.crm.common.exception.ResourceNotFoundException;
import com.vivemed.crm.customer.api.dto.CreateCustomerRequest;
import com.vivemed.crm.customer.api.dto.CustomerResponse;
import com.vivemed.crm.customer.api.dto.UpdateCustomerRequest;
import com.vivemed.crm.customer.domain.Customer;
import com.vivemed.crm.customer.infrastructure.persistence.CustomerRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Transactional
    public CustomerResponse create(CreateCustomerRequest request) {
        String document = normalizeNullable(request.document());

        if (document != null && customerRepository.existsByDocument(document)) {
            throw new DuplicateResourceException(
                    "Já existe um cliente cadastrado com este documento"
            );
        }

        Customer customer = new Customer(
                request.name().trim(),
                normalizeNullable(request.companyName()),
                document,
                normalizeNullable(request.email()),
                normalizeNullable(request.phone())
        );

        Customer savedCustomer = customerRepository.save(customer);

        return CustomerResponse.from(savedCustomer);
    }

    @Transactional(readOnly = true)
    public Page<CustomerResponse> list(String search, Pageable pageable) {
        if (search == null || search.isBlank()) {
            return customerRepository
                    .findAll(pageable)
                    .map(CustomerResponse::from);
        }

        return customerRepository
                .findByNameContainingIgnoreCase(search.trim(), pageable)
                .map(CustomerResponse::from);
    }

    @Transactional(readOnly = true)
    public CustomerResponse findById(UUID id) {
        return CustomerResponse.from(findCustomerById(id));
    }

    @Transactional
    public CustomerResponse update(
            UUID id,
            UpdateCustomerRequest request
    ) {
        Customer customer = findCustomerById(id);
        String document = normalizeNullable(request.document());

        if (
                document != null
                        && customerRepository.existsByDocumentAndIdNot(document, id)
        ) {
            throw new DuplicateResourceException(
                    "Já existe outro cliente cadastrado com este documento"
            );
        }

        customer.updateDetails(
                request.name().trim(),
                normalizeNullable(request.companyName()),
                document,
                normalizeNullable(request.email()),
                normalizeNullable(request.phone())
        );

        Customer updatedCustomer = customerRepository.saveAndFlush(customer);
        return CustomerResponse.from(updatedCustomer);
    }@Transactional
    public CustomerResponse activate(UUID id) {
        Customer customer = findCustomerById(id);

        customer.activate();

        Customer updatedCustomer = customerRepository.saveAndFlush(customer);

        return CustomerResponse.from(updatedCustomer);
    }

    @Transactional
    public CustomerResponse deactivate(UUID id) {
        Customer customer = findCustomerById(id);

        customer.deactivate();

        Customer updatedCustomer = customerRepository.saveAndFlush(customer);

        return CustomerResponse.from(updatedCustomer);
    }

    private Customer findCustomerById(UUID id) {
        return customerRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cliente não encontrado"
                ));
    }

    private String normalizeNullable(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }

        return value.trim();
    }
}