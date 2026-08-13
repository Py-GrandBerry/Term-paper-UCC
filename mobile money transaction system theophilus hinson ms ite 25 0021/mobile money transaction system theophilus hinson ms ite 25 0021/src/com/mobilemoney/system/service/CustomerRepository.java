package com.mobilemoney.system.service;

import com.mobilemoney.system.exception.InvalidInputException;
import com.mobilemoney.system.model.Customer;
import com.mobilemoney.system.model.NetworkProvider;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class CustomerRepository {
    private final List<Customer> customers = new ArrayList<>();

    public CustomerRepository() {
        seed();
    }

    public List<Customer> getCustomers() {
        return Collections.unmodifiableList(customers);
    }

    public void add(Customer customer) throws InvalidInputException {
        if (customer == null) {
            throw new InvalidInputException("Customer is required.");
        }
        if (findByPhone(customer.getPhoneNumber()).isPresent()) {
            throw new InvalidInputException("A wallet already exists for this phone number.");
        }
        customers.add(customer);
    }

    public boolean removeByPhone(String phone) {
        return customers.removeIf(customer -> customer.getPhoneNumber().equals(phone));
    }

    public Optional<Customer> findByPhone(String phone) {
        if (phone == null) {
            return Optional.empty();
        }
        return customers.stream()
                .filter(customer -> customer.getPhoneNumber().equals(phone.trim()))
                .findFirst();
    }

    public List<Customer> search(String query) {
        if (query == null || query.trim().isEmpty()) {
            return getCustomers();
        }
        String needle = query.trim().toLowerCase();
        return customers.stream()
                .filter(customer -> customer.getFullName().toLowerCase().contains(needle)
                        || customer.getPhoneNumber().toLowerCase().contains(needle)
                        || customer.getNationalId().toLowerCase().contains(needle)
                        || customer.getWallet().getNetworkProvider().getLabel().toLowerCase().contains(needle))
                .collect(Collectors.toList());
    }

    private void seed() {
        try {
            customers.add(new Customer("MMT101", "Daniel Kwesi Afful", "0247102030", "GHA-7102030", NetworkProvider.MTN, 735.00));
            customers.add(new Customer("MMT102", "Hawa Abubakar Sulemana", "0208405060", "GHA-8405060", NetworkProvider.TELECEL, 260.25));
            customers.add(new Customer("MMT103", "Benedicta Araba Essel", "0279304050", "GHA-9304050", NetworkProvider.AIRTELTIGO, 1180.50));
        } catch (InvalidInputException ex) {
            throw new IllegalStateException("Could not create sample mobile money customers.", ex);
        }
    }
}
