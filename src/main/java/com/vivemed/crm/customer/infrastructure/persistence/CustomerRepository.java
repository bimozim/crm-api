package com.vivemed.crm.customer.infrastructure.persistence;

import com.vivemed.crm.customer.domain.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CustomerRepository extends JpaRepository<Customer, UUID> {

    boolean existsByDocument(String document);

    boolean existsByDocumentAndIdNot(String document, UUID id);

    Page<Customer> findByNameContainingIgnoreCase(
            String name,
            Pageable pageable
    );
}