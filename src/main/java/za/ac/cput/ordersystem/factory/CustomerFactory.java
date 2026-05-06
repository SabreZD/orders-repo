package za.ac.cput.ordersystem.factory;

import za.ac.cput.ordersystem.domain.Customer;
import za.ac.cput.ordersystem.domain.Name;
import za.ac.cput.ordersystem.util.Helper;

import java.util.UUID;

public class CustomerFactory {
    public static Customer createCustomer(
            String firstName,
            String lastName,
            String email,
            String mobileNumber
    ) {

        if (Helper.isNullOrEmpty(firstName) || Helper.isNullOrEmpty(lastName)) {
            throw new IllegalArgumentException("Name is required");
        }

        if (Helper.isNullOrEmpty(email)) {
            throw new IllegalArgumentException("Email is required");
        }

        if (Helper.isNullOrEmpty(mobileNumber)) {
            throw new IllegalArgumentException("Mobile number is required");
        }

        Name name = new Name.Builder()
                .setFirstName(firstName)
                .setLastName(lastName)
                .build();

        if (name == null) {
            throw new IllegalArgumentException("Invalid name");
        }

        return new Customer.Builder()
                .id(generateCustomerId())
                .name(name)
                .email(email)
                .mobileNumber(mobileNumber)
                .build();
    }

    private static String generateCustomerId() {
        return "CUST-" + UUID.randomUUID().toString();
    }
}
