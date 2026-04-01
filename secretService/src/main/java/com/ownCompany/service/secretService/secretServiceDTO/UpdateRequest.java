package com.ownCompany.service.secretService.secretServiceDTO;


import lombok.Data;
import org.springframework.validation.annotation.Validated;

@Data
public class UpdateRequest {
    private String name;
    private int id;

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}