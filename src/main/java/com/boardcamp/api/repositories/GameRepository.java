package com.boardcamp.api.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.boardcamp.api.models.GameModels; 

@Repository
public interface GameRepository extends JpaRepository<GameModels, Long> {
    
    boolean existsByName(String name);
}