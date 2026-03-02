package com.boardcamp.api.unit;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import org.springframework.boot.test.context.SpringBootTest;


import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import com.boardcamp.api.dtos.CustomerDTO;
import com.boardcamp.api.exceptions.ConflictException;
import com.boardcamp.api.exceptions.ResourceNotFoundException;
import com.boardcamp.api.models.CustomerModels;
import com.boardcamp.api.repositories.CustomerRepository;
import com.boardcamp.api.service.CustomerService;

@SpringBootTest
class CustomerServiceTest {

    @Mock
    private CustomerRepository customerRepository;

    @InjectMocks
    private CustomerService customerService;

    @Test
    void shouldSaveCustomerSuccessfully() {
        
        CustomerDTO dto = new CustomerDTO("João", "21998899222", "01234567890");
        when(customerRepository.existsByCpf(dto.getCpf())).thenReturn(false);
        
        
        customerService.create(dto); 
        
        
        verify(customerRepository, times(1)).save(any(CustomerModels.class));
    }

    @Test
    void shouldThrowConflictWhenCpfExists() {
        
        CustomerDTO dto = new CustomerDTO("João", "21998899222", "01234567890");
        when(customerRepository.existsByCpf(dto.getCpf())).thenReturn(true);

        
        assertThrows(ConflictException.class, () -> customerService.create(dto));
    }

    @Test
    void shouldThrowNotFoundWhenCustomerDoesNotExist() {
       
        when(customerRepository.findById(1L)).thenReturn(Optional.empty());
        
        
        assertThrows(ResourceNotFoundException.class, () -> customerService.findById(1L));
    }
}