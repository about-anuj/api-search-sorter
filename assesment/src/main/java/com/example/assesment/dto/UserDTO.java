package com.example.assesment.dto;


public class UserDTO {
    public Long id;
    public String firstName;
    public String lastName;
    public String maidenName;
    public Integer age;
    public String gender;
    public String email;
    public String phone;
    public String username;
    public String password;
    public String birthDate;
    public String image;
    public String bloodGroup;
    public Double height;
    public Double weight;
    public String eyeColor;
    public String ein;
    public String ssn;
    public String userAgent;
    public String university;
    public String role;

    public HairDTO hair;
    public AddressDTO address;
    public BankDTO bank;
    public CompanyDTO company;
    public CryptoDTO crypto;

    // Nested DTO classes
    public static class HairDTO {
        public String color;
        public String type;
    }

    public static class AddressDTO {
        public String address;
        public String city;
        public String state;
        public String stateCode;
        public String postalCode;
        public String country;
        public CoordinatesDTO coordinates;
    }

    public static class CoordinatesDTO {
        public Double lat;
        public Double lng;
    }

    public static class BankDTO {
        public String cardExpire;
        public String cardNumber;
        public String cardType;
        public String currency;
        public String iban;
    }

    public static class CompanyDTO {
        public String department;
        public String name;
        public String title;
        public CompanyAddressDTO companyAddress;
    }

    public static class CompanyAddressDTO {
        public String address;
        public String city;
        public String state;
        public String stateCode;
        public String postalCode;
        public String country;
        public CoordinatesDTO coordinates;
    }

    public static class CryptoDTO {
        public String coin;
        public String wallet;
        public String network;
    }
}
