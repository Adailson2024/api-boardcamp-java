package com.boardcamp.api.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.boardcamp.api.models.GameModels; 
import com.boardcamp.api.dtos.GameDTO;      
import com.boardcamp.api.repositories.GameRepository;
import com.boardcamp.api.exceptions.BadRequestException; 
import com.boardcamp.api.exceptions.ConflictException;   

@Service
public class GameService {

    private final GameRepository gameRepository;

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public List<GameModels> listAll() {
        return gameRepository.findAll();
    }

    public GameModels create(GameDTO dto) {
        if (dto.getName() == null || dto.getName().trim().isEmpty()) {
            throw new BadRequestException("Name is required");
        }

        if (dto.getStockTotal() == null || dto.getStockTotal() <= 0 ||
            dto.getPricePerDay() == null || dto.getPricePerDay() <= 0) {
            throw new BadRequestException("Stock and price must be greater than 0");
        }

        if (gameRepository.existsByName(dto.getName())) {
            throw new ConflictException("Game name already exists");
        }

        GameModels game = new GameModels();
        game.setName(dto.getName());
        game.setImage(dto.getImage());
        game.setStockTotal(dto.getStockTotal());
        game.setPricePerDay(dto.getPricePerDay());

        return gameRepository.save(game);
    }
}