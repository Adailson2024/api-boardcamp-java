package com.boardcamp.api.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;


import org.springframework.stereotype.Service;

import com.boardcamp.api.dtos.RentalDTO;
import com.boardcamp.api.models.RentalModels;   
import com.boardcamp.api.models.CustomerModels; 
import com.boardcamp.api.models.GameModels;     
import com.boardcamp.api.repositories.RentalRepository;
import com.boardcamp.api.repositories.GameRepository;
import com.boardcamp.api.repositories.CustomerRepository;
import com.boardcamp.api.exceptions.ResourceNotFoundException;
import com.boardcamp.api.exceptions.BadRequestException;
import com.boardcamp.api.exceptions.UnprocessableEntityException;

@Service
public class RentalService {
    private final RentalRepository rentalRepository;
    private final GameRepository gameRepository;
    private final CustomerRepository customerRepository;

    public RentalService(
        RentalRepository rentalRepository, 
        GameRepository gameRepository, 
        CustomerRepository customerRepository
    ) {
        this.rentalRepository = rentalRepository;
        this.gameRepository = gameRepository;
        this.customerRepository = customerRepository;
    }

    public List<RentalModels> listAll() {
        return rentalRepository.findAll();
    }

    public void deleteRental(Long id) {
        RentalModels rental = rentalRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Rental not found"));

        if (rental.getReturnDate() == null) {
            throw new BadRequestException("Cannot delete an ongoing rental");
        }
        rentalRepository.delete(rental);
    }

    public RentalModels createRental(RentalDTO dto) {
        GameModels game = gameRepository.findById(dto.getGameId())
            .orElseThrow(() -> new ResourceNotFoundException("Game not found"));
        
        CustomerModels customer = customerRepository.findById(dto.getCustomerId())
            .orElseThrow(() -> new ResourceNotFoundException("Customer not found"));

        long activeRentals = rentalRepository.countByGameIdAndReturnDateIsNull(game.getId());
        if (activeRentals >= game.getStockTotal()) {
            throw new UnprocessableEntityException("No games available in stock");
        }

        RentalModels rental = new RentalModels();
        rental.setCustomer(customer);
        rental.setGame(game);
        rental.setRentDate(LocalDate.now());
        rental.setDaysRented(dto.getDaysRented());
        rental.setOriginalPrice(dto.getDaysRented() * game.getPricePerDay());
        rental.setReturnDate(null);
        rental.setDelayFee(0);

        return rentalRepository.save(rental);
    }

    public RentalModels finishRental(Long id) {
        RentalModels rental = rentalRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Rental not found"));

        if (rental.getReturnDate() != null) {
            throw new UnprocessableEntityException("Rental already finished");
        }

        LocalDate today = LocalDate.now();
        rental.setReturnDate(today);

        long daysPassed = ChronoUnit.DAYS.between(rental.getRentDate(), today);
        long delay = daysPassed - rental.getDaysRented();
        
        if (delay > 0) {
            rental.setDelayFee((int) delay * rental.getGame().getPricePerDay());
        } else {
            rental.setDelayFee(0);
        }

        return rentalRepository.save(rental);
    }
}