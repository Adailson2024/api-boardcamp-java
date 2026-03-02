package com.boardcamp.api.controllers;

import java.util.List; 

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.boardcamp.api.dtos.RentalDTO;
import com.boardcamp.api.models.RentalModels; 
import com.boardcamp.api.service.RentalService;

@RestController
@RequestMapping("/rentals")
public class RentalController {

    
    private final RentalService rentalService;

    public RentalController(RentalService rentalService) {
        this.rentalService = rentalService;
    }

    @GetMapping
    public ResponseEntity<List<RentalModels>> listAll() {
        return ResponseEntity.ok(rentalService.listAll());
    }

    @PostMapping
    public ResponseEntity<RentalModels> create(@RequestBody RentalDTO rentalDto) {
        RentalModels newRental = rentalService.createRental(rentalDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(newRental);
    }

    @PostMapping("/{id}/return")
    public ResponseEntity<RentalModels> finish(@PathVariable Long id) {
        return ResponseEntity.ok(rentalService.finishRental(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        rentalService.deleteRental(id);
        return ResponseEntity.noContent().build(); 
    }
}