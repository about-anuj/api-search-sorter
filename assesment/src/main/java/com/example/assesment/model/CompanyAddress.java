package com.example.assesment.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CompanyAddress {
    private String companyAddress;
    private String companyCity;
    private String companyState;
    private String companyStateCode;
    private String companyPostalCode;
    private String companyCountry;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name="lat", column=@Column(name="company_lat")),
            @AttributeOverride(name="lng", column=@Column(name="company_lng"))
    })
    private Coordinates coordinates;
}