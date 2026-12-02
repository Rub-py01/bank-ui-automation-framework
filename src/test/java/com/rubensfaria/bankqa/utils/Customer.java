package com.rubensfaria.bankqa.utils;

/** Immutable test customer used to register a new ParaBank user. */
public record Customer(
        String firstName,
        String lastName,
        String street,
        String city,
        String state,
        String zipCode,
        String phone,
        String ssn,
        String username,
        String password) {
}
