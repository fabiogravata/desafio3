package com.fabiooliveira.desafiocap3.dto;

import com.fabiooliveira.desafiocap3.entities.Client;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDate;

public class ClientDTO {

    public ClientDTO(){};

    public ClientDTO(Long id, String name, String cpf, Double income, LocalDate birthDate, Integer children) {
        this.id = id;
        this.name = name;
        this.cpf = cpf;
        this.income = income;
        this.birthDate = birthDate;
        this.children = children;
    }

    public ClientDTO(Client entity) {
        this.id = entity.getId();
        this.name = entity.getName();
        this.cpf = entity.getCpf();
        this.income = entity.getIncome();
        this.birthDate = entity.getBirthDate();
        this.children = entity.getChildren();
    }

    private Long id;
    @NotBlank(message = "Campo requerido")
    private String name;
    private String cpf;
    private Double income;
    @PastOrPresent(message = "Data deve ser menor que a data atual")
    private LocalDate birthDate;
    private Integer children;

    @JsonProperty(index = 0)
    public Long getId() {
        return id;
    }

    @JsonProperty(index = 1)
    public String getName() {
        return name;
    }

    @JsonProperty(index = 2)
    public String getCpf() {
        return cpf;
    }

    @JsonProperty(index = 3)
    public Double getIncome() {
        return income;
    }

    @JsonProperty(index = 4)
    public LocalDate getBirthDate() {
        return birthDate;
    }

    @JsonProperty(index = 5)
    public Integer getChildren() {
        return children;
    }











}
