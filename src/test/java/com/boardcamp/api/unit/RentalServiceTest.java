package com.boardcamp.api.unit;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;
import org.junit.jupiter.api.Test;

import org.mockito.InjectMocks;
import org.mockito.Mock;

import org.springframework.boot.test.context.SpringBootTest;

import com.boardcamp.api.dtos.RentalDTO;
import com.boardcamp.api.exceptions.BadRequestException;
import com.boardcamp.api.exceptions.ResourceNotFoundException;
import com.boardcamp.api.exceptions.UnprocessableEntityException;
import com.boardcamp.api.models.CustomerModels;
import com.boardcamp.api.models.GameModels;
import com.boardcamp.api.models.RentalModels;
import com.boardcamp.api.repositories.CustomerRepository;
import com.boardcamp.api.repositories.GameRepository;
import com.boardcamp.api.repositories.RentalRepository;
import com.boardcamp.api.service.RentalService;

@SpringBootTest
class RentalServiceTest {

    @Mock
    private RentalRepository rentalRepository;

    @Mock
    private GameRepository gameRepository;

    @Mock
    private CustomerRepository customerRepository; 

    @InjectMocks
    private RentalService rentalService;

    @Test
void shouldThrowUnprocessableEntityWhenNoStock() {
    GameModels game = new GameModels(1L, "Jogo", "http://image.jpg/", 1, 1500);
    RentalDTO dto = new RentalDTO(1L, 1L, 3);

    when(customerRepository.findById(1L))
        .thenReturn(Optional.of(new CustomerModels()));

    when(gameRepository.findById(1L))
        .thenReturn(Optional.of(game));

    when(rentalRepository.countByGameIdAndReturnDateIsNull(1L))
        .thenReturn(1L);

    assertThrows(UnprocessableEntityException.class,
        () -> rentalService.createRental(dto));
}

    @Test
    void shouldThrowNotFoundWhenGameDoesNotExist() {
        
        RentalDTO dto = new RentalDTO(1L, 99L, 3);
        when(gameRepository.findById(99L)).thenReturn(Optional.empty());

        
        assertThrows(ResourceNotFoundException.class, () -> rentalService.createRental(dto));
    }

    @Test
    void shouldThrowBadRequestWhenDeletingOpenRental() {
        RentalModels rental = new RentalModels();
        rental.setReturnDate(null); 
        when(rentalRepository.findById(1L)).thenReturn(Optional.of(rental));
        
       
        assertThrows(BadRequestException.class, () -> rentalService.deleteRental(1L));
    }
}
