package com.example.CRUD_Student_DB.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@Entity
@NoArgsConstructor
public class Students {
    private String name;
    @Id
    private int rollNo;
    private char gender;
    private String address;

}
