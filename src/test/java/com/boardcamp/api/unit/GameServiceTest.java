package com.boardcamp.api.unit;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import org.springframework.boot.test.context.SpringBootTest;


import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import com.boardcamp.api.dtos.GameDTO;
import com.boardcamp.api.exceptions.ConflictException;
import com.boardcamp.api.models.GameModels;
import com.boardcamp.api.repositories.GameRepository;
import com.boardcamp.api.service.GameService;

@SpringBootTest 
class GameServiceTest {

    @InjectMocks
    private GameService gameService;

    @Mock
    private GameRepository gameRepository;

    @Test
    void givenRepeatedGameName_whenCreatingGame_thenThrowsError() {
        
        GameDTO gameDto = new GameDTO("Banco Imobiliário", "http://image.jpg", 3, 1500);
        doReturn(true).when(gameRepository).existsByName(any());

        
        ConflictException exception = assertThrows(
            ConflictException.class,
            () -> gameService.create(gameDto) 
        );

        
        verify(gameRepository, times(1)).existsByName(any());
        verify(gameRepository, times(0)).save(any());
        assertNotNull(exception);
        assertEquals("Game name already exists", exception.getMessage());
    }

    @Test
    void givenValidGame_whenCreatingGame_thenCreatesGame() {
        
        GameDTO gameDto = new GameDTO("Banco Imobiliário", "http://image.jpg", 3, 1500);
        
        
        GameModels newGame = new GameModels();
        newGame.setName(gameDto.getName());

        doReturn(false).when(gameRepository).existsByName(any());
        doReturn(newGame).when(gameRepository).save(any());

        
        GameModels result = gameService.create(gameDto);

        
        verify(gameRepository, times(1)).existsByName(any());
        verify(gameRepository, times(1)).save(any());
        assertEquals(newGame.getName(), result.getName());
    }
}