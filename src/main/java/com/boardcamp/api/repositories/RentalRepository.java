package com.boardcamp.api.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.boardcamp.api.models.RentalModels;

@Repository
public interface RentalRepository extends JpaRepository<RentalModels, Long> {
    
    long countByGameIdAndReturnDateIsNull(Long gameId);
}