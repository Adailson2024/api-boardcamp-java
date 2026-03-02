package com.boardcamp.api.integration;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;

import com.boardcamp.api.dtos.GameDTO;
import com.boardcamp.api.models.GameModels;
import com.boardcamp.api.repositories.GameRepository;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
public class GameIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private GameRepository gameRepository;

    @BeforeEach
    public void cleanUpDatabase() {
        gameRepository.deleteAll();
    }

    @Test
    void givenRepeatedGameName_whenCreatingGame_thenStatusConflict() {
        
        GameModels existingGame = new GameModels(null, "Banco Imobiliário", "http://", 3, 1500);
        gameRepository.save(existingGame);

        GameDTO newGame = new GameDTO("Banco Imobiliário", "http://", 5, 2000);
        HttpEntity<GameDTO> body = new HttpEntity<>(newGame);

        
        ResponseEntity<String> response = restTemplate.exchange("/games", HttpMethod.POST, body, String.class);

        
        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        assertEquals(1, gameRepository.count());
    }
}