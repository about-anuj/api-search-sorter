package com.example.assesment.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")
public class User {

    @Id
    private Long id;

    private String firstName;
    private String lastName;
    private String maidenName;
    private Integer age;
    private String gender;
    private String email;
    private String phone;
    private String username;
    private String password;
    private String birthDate;
    private String image;
    private String bloodGroup;
    private Double height;
    private Double weight;
    private String eyeColor;
    private String ein;
    private String ssn;
    private String userAgent;
    private String university;
    private String role;

    @Embedded
    private Hair hair;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name="lat", column=@Column(name="home_lat")),
            @AttributeOverride(name="lng", column=@Column(name="home_lng"))
    })
    private Address address;

    @Embedded
    private Bank bank;

    @Embedded
    private Company company;

    @Embedded
    private Crypto crypto;
}

