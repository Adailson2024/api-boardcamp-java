package com.boardcamp.api.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class RentalDTO {
    @NotNull
    private Long customerId;

    @NotNull
    private Long gameId;

    @NotNull
    @Min(1)
    private Integer daysRented;

    public RentalDTO() {}

    public RentalDTO(Long customerId, Long gameId, Integer daysRented) {
        this.customerId = customerId;
        this.gameId = gameId;
        this.daysRented = daysRented;
    }

    public Long getCustomerId() { return customerId; }
    public Long getGameId() { return gameId; }
    public Integer getDaysRented() { return daysRented; }

    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public void setGameId(Long gameId) { this.gameId = gameId; }
    public void setDaysRented(Integer daysRented) { this.daysRented = daysRented; }
}
