package com.rubensfaria.bankqa.utils;

import java.util.UUID;

/**
 * Builds unique, fictional customers so that scenarios never depend on each other
 * (the demo bank is shared and has no seeded users).
 */
public final class TestDataFactory {

    private static final String DEFAULT_PASSWORD = "Passw0rd!";

    private TestDataFactory() {
    }

    public static Customer newCustomer() {
        String suffix = UUID.randomUUID().toString().replace("-", "").substring(0, 10);
        return new Customer(
                "Alex",
                "Tester",
                "100 Main Street",
                "Charlotte",
                "NC",
                "28202",
                "7045550123",
                "123-45-6789",
                "qa_" + suffix,
                DEFAULT_PASSWORD);
    }

    public static Customer newCustomerWithUsername(String username) {
        Customer base = newCustomer();
        return new Customer(base.firstName(), base.lastName(), base.street(), base.city(), base.state(),
                base.zipCode(), base.phone(), base.ssn(), username, base.password());
    }
}
