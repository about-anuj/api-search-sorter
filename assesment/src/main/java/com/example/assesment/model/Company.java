package com.example.assesment.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Company {
    private String department;
    private String name;
    private String title;


    private CompanyAddress address;
}