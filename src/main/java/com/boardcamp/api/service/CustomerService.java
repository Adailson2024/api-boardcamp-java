package com.boardcamp.api.service;

import java.util.List;

import org.springframework.stereotype.Service;
import com.boardcamp.api.models.CustomerModels; 
import com.boardcamp.api.dtos.CustomerDTO;
import com.boardcamp.api.repositories.CustomerRepository;
import com.boardcamp.api.exceptions.ResourceNotFoundException;
import com.boardcamp.api.exceptions.ConflictException;

@Service

public class CustomerService {

    
    private final CustomerRepository customerRepository;
    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    public List<CustomerModels> listAll() {
        return customerRepository.findAll();
    }

    public CustomerModels findById(Long id) {
        if(id==null){
            throw new ResourceNotFoundException("Customer not found");
        }
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
    }

    public CustomerModels create(CustomerDTO dto) {
        if (customerRepository.existsByCpf(dto.getCpf())) {
            throw new ConflictException("CPF already registered");
        }

        CustomerModels customer = new CustomerModels();
        customer.setName(dto.getName());
        customer.setPhone(dto.getPhone());
        customer.setCpf(dto.getCpf());

        return customerRepository.save(customer);
    }
}