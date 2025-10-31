package com.example.paymentgateway.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.*;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin(origins = "*") // allow frontend calls
public class PaymentController {

    private final List<Map<String, Object>> payments = new ArrayList<>();

    // Create a new payment (mock)
    @PostMapping("/create")
    public ResponseEntity<Map<String, Object>> createPayment(@RequestBody Map<String, Object> data) {
        try {
            Object amountObj = data.get("amount");
            double amount = Double.parseDouble(amountObj.toString());

            // Simulate creating a payment ID
            String paymentId = UUID.randomUUID().toString();

            Map<String, Object> payment = new HashMap<>();
            payment.put("id", paymentId);
            payment.put("amount", amount);
            payment.put("status", "success");
            payment.put("timestamp", new Date());

            payments.add(payment);

            return ResponseEntity.ok(payment);
        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("timestamp", new Date());
            error.put("status", 500);
            error.put("error", e.getMessage());
            error.put("path", "/api/payment/create");
            return ResponseEntity.status(500).body(error);
        }
    }

    // View all payments
    @GetMapping("/all")
    public ResponseEntity<List<Map<String, Object>>> getAllPayments() {
        return ResponseEntity.ok(payments);
    }

    @DeleteMapping("/reset")
public ResponseEntity<Map<String, String>> resetPayments() {
    payments.clear();
    Map<String, String> response = new HashMap<>();
    response.put("status", "all payments cleared");
    response.put("timestamp", Instant.now().toString());
    return ResponseEntity.ok(response);
}

}
