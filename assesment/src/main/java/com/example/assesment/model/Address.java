package com.example.assesment.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Address {
    private String address;
    private String city;
    private String state;
    private String stateCode;
    private String postalCode;
    private String country;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name="lat", column=@Column(name="home_lat")),
            @AttributeOverride(name="lng", column=@Column(name="home_lng"))
    })
    private Coordinates coordinates;
}



