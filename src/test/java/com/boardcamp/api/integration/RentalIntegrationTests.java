package com.boardcamp.api.integration;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;

import com.boardcamp.api.dtos.RentalDTO;
import com.boardcamp.api.models.CustomerModels;
import com.boardcamp.api.models.GameModels;
import com.boardcamp.api.models.RentalModels;
import com.boardcamp.api.repositories.CustomerRepository;
import com.boardcamp.api.repositories.GameRepository;
import com.boardcamp.api.repositories.RentalRepository;

import java.time.LocalDate;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
public class RentalIntegrationTests {

    @Autowired private TestRestTemplate restTemplate;
    @Autowired private RentalRepository rentalRepository;
    @Autowired private CustomerRepository customerRepository;
    @Autowired private GameRepository gameRepository;

    @AfterEach
    public void cleanUpDatabase() {
        rentalRepository.deleteAll();
        customerRepository.deleteAll();
        gameRepository.deleteAll();
    }

    @Test
    void givenValidRental_whenCreatingRental_thenStatus201() {
        CustomerModels customer = customerRepository.save(
            new CustomerModels(null, "João", "123", "01234567890")
        );

        GameModels game = gameRepository.save(
            new GameModels(null, "Chess", "img", 5, 1500)
        );

        RentalDTO rentalDto = new RentalDTO(customer.getId(), game.getId(), 3);
        HttpEntity<RentalDTO> body = new HttpEntity<>(rentalDto);

        ResponseEntity<Object> response =
            restTemplate.exchange("/rentals", HttpMethod.POST, body, Object.class);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(1, rentalRepository.count());
    }

    @Test
    void givenNoStock_whenCreatingRental_thenStatus422() {
        CustomerModels customer1 = customerRepository.save(
            new CustomerModels(null, "João", "123", "01234567890")
        );

        CustomerModels customer2 = customerRepository.save(
            new CustomerModels(null, "Maria", "456", "11122233344")
        );

        GameModels game = gameRepository.save(
            new GameModels(null, "Chess", "img", 1, 1500)
        );

        RentalModels activeRental = new RentalModels();
        activeRental.setCustomer(customer1);
        activeRental.setGame(game);
        activeRental.setRentDate(LocalDate.now());
        activeRental.setDaysRented(3);
        activeRental.setOriginalPrice(4500);
        activeRental.setReturnDate(null);
        activeRental.setDelayFee(0); 

        rentalRepository.save(activeRental);

        RentalDTO rentalDto = new RentalDTO(customer2.getId(), game.getId(), 2);
        HttpEntity<RentalDTO> body = new HttpEntity<>(rentalDto);

        ResponseEntity<String> response =
            restTemplate.exchange("/rentals", HttpMethod.POST, body, String.class);

        assertEquals(422, response.getStatusCode().value());
    }

    @Test
    void givenValidId_whenFinishingRental_thenStatus200AndCalculateFee() {
        CustomerModels customer = customerRepository.save(
            new CustomerModels(null, "João", "123", "01234567890")
        );

        GameModels game = gameRepository.save(
            new GameModels(null, "Chess", "img", 5, 1000)
        );

        RentalModels rental = new RentalModels();
        rental.setCustomer(customer);
        rental.setGame(game);
        rental.setRentDate(LocalDate.now().minusDays(5));
        rental.setDaysRented(2);
        rental.setOriginalPrice(2000);
        rental.setReturnDate(null);
        rental.setDelayFee(0); 

        RentalModels savedRental = rentalRepository.save(rental);

        ResponseEntity<RentalModels> response =
            restTemplate.exchange(
                "/rentals/" + savedRental.getId() + "/return",
                HttpMethod.POST,
                null,
                RentalModels.class
            );

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(3000, response.getBody().getDelayFee());
    }
}