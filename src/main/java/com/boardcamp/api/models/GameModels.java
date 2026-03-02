package com.boardcamp.api.models;

import jakarta.persistence.*;

@Entity
@Table(name = "games")
public class GameModels {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    private String image;

    @Column(nullable = false)
    private Integer stockTotal;

    @Column(nullable = false)
    private Integer pricePerDay;

    public GameModels() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public Integer getStockTotal() { return stockTotal; }
    public void setStockTotal(Integer stockTotal) { this.stockTotal = stockTotal; }

    public Integer getPricePerDay() { return pricePerDay; }
    public void setPricePerDay(Integer pricePerDay) { this.pricePerDay = pricePerDay; }
    
    public GameModels(Long id, String name, String image, Integer stockTotal, Integer pricePerDay) {
    this.id = id;
    this.name = name;
    this.image = image;
    this.stockTotal = stockTotal;
    this.pricePerDay = pricePerDay;
}
}