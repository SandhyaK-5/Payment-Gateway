package com.example.paymentgateway.repository;

import com.example.paymentgateway.model.Payment;
import java.util.*;

import org.springframework.stereotype.Repository;

@Repository
public class PaymentRepository {
    private final Map<String, Payment> store = new HashMap<>();

    public Payment save(Payment payment) {
        store.put(payment.getId(), payment);
        return payment;
    }

    public List<Payment> findAll() {
        return new ArrayList<>(store.values());
    }

    public Payment findById(String id) {
        return store.get(id);
    }
}
