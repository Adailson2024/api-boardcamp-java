package com.boardcamp.api.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.boardcamp.api.models.CustomerModels;

@Repository
public interface CustomerRepository extends JpaRepository<CustomerModels, Long> {
    boolean existsByCpf(String cpf);
}