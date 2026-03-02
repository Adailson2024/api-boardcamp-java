package com.boardcamp.api.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class GameDTO {
    @NotBlank
    private String name;
    private String image;

    @NotNull
    @Min(1)
    private Integer stockTotal;

    @NotNull
    @Min(1)
    private Integer pricePerDay;

    public GameDTO() {}

    public String getName() { return name; }
    public String getImage() { return image; }
    public Integer getStockTotal() { return stockTotal; }
    public Integer getPricePerDay() { return pricePerDay; }
    
    
    public GameDTO(String name, String image, Integer stockTotal, Integer pricePerDay) {
    this.name = name;
    this.image = image;
    this.stockTotal = stockTotal;
    this.pricePerDay = pricePerDay;
}
}
