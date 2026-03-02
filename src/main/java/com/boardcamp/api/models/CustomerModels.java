package com.boardcamp.api.models;

import jakarta.persistence.*;

@Entity
@Table(name = "customers")
public class CustomerModels {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String phone;

    @Column(nullable = false, length = 11, unique = true)
    private String cpf;

    public CustomerModels() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public CustomerModels(Long id, String name, String phone, String cpf) {
    this.id = id;
    this.name = name;
    this.phone = phone;
    this.cpf = cpf;
}
}