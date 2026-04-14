package com.torben.dreambank.user;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String firstName;
    private String lastName;

    private String email;
    private String password;

    private LocalDate dateOfBirth;
    private String telephoneNumber;

    private String streetAddress;
    private String city;
    private String state;
    private String zipCode;
    private String country;

    private String idType;
    private String idNumber;

    private String employmentStatus;
    private BigDecimal annualIncome;

    public String getFullName() {
        return this.firstName + " " + this.lastName;
    }
}
