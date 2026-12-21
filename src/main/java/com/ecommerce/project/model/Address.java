package com.ecommerce.project.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "addresses")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long addressId;

    @NotBlank
    @Size(min = 5 , message = "Steet name must be atleast 5 characters")
    private  String street;

    @NotBlank
    @Size(min = 5 , message = "Building name must be atleast 5 characters")
    private  String buildingName;

    @NotBlank
    @Size(min = 5 , message = "City name must be atleast 5 characters")
    private  String city;

    @NotBlank
    @Size(min = 5 , message = "State name must be atleast 5 characters")
    private  String state;

    @NotBlank
    @Size(min = 5 , message = "Country name must be atleast 2 characters")
    private  String country;

    @NotBlank
    @Size(min = 5 , message = "PinCode name must be atleast 6 characters")
    private  String pinCode;

    @ToString.Exclude
    @ManyToMany(mappedBy = "addresses")
    private List<User> users = new ArrayList<>();

    public Address(String street, String buildingName, String city, String state, String country, String pinCode) {
        this.street = street;
        this.buildingName = buildingName;
        this.city = city;
        this.state = state;
        this.country = country;
        this.pinCode = pinCode;
    }
}
