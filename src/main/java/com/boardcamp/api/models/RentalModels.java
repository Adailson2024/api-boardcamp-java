package com.boardcamp.api.models;

import java.time.LocalDate;
import jakarta.persistence.*;

@Entity
@Table(name = "rentals")
public class RentalModels {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private LocalDate rentDate;
    private LocalDate returnDate;
    private Integer daysRented;

    @Column(name = "original_price", nullable = false)
    private Integer originalPrice;

    private Integer delayFee;

    @ManyToOne
    @JoinColumn(name = "customerId")
    private CustomerModels customer;

    @ManyToOne
    @JoinColumn(name = "gameId")
    private GameModels game;

    public RentalModels() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getRentDate() { return rentDate; }
    public void setRentDate(LocalDate rentDate) { this.rentDate = rentDate; }

    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }

    public Integer getDaysRented() { return daysRented; }
    public void setDaysRented(Integer daysRented) { this.daysRented = daysRented; }

    public Integer getOriginalPrice() { return originalPrice; }
    public void setOriginalPrice(Integer originalPrice) { this.originalPrice = originalPrice; }

    public Integer getDelayFee() { return delayFee; }
    public void setDelayFee(Integer delayFee) { this.delayFee = delayFee; }

    public CustomerModels getCustomer() { return customer; }
    public void setCustomer(CustomerModels customer) { this.customer = customer; }

    public GameModels getGame() { return game; }
    public void setGame(GameModels game) { this.game = game; }
}