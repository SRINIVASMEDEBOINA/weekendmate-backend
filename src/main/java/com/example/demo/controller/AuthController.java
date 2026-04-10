package com.example.demo.controller;

import com.example.demo.dto.auth.AuthResponse;
import com.example.demo.dto.auth.CreateOrderRequest;
import com.example.demo.dto.auth.LoginRequest;
import com.example.demo.dto.auth.RegisterRequest;
import com.example.demo.service.AuthService;
import com.razorpay.*;
import org.json.JSONObject;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Value;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService service;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        return service.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return service.login(request);
    }
    

    @Value("${razorpay.key_id}")
    private String keyId;

    @Value("${razorpay.key_secret}")
    private String keySecret;

    /**
     * Browser / address bar always sends GET — does not create an order. Explains how to call POST.
     */
    @GetMapping("/create-order")
    public ResponseEntity<Map<String, String>> createOrderNotPost() {
        return ResponseEntity.ok(Map.of(
                "error", "Wrong HTTP method",
                "detail", "Razorpay order is created only with POST. Opening this URL in Chrome uses GET.",
                "fix", "Use Postman (method POST), or: fetch('/api/auth/create-order', { method: 'POST', headers: { 'Content-Type': 'application/json' } })"));
    }

    /**
     * Creates a Razorpay order; response JSON includes {@code id} (order id). You do not send Razorpay's
     * order id here — you receive it. Optional JSON body: {@code amount} (paise), {@code currency}, {@code receipt}.
     */
    @PostMapping("/create-order")
    public ResponseEntity<?> createOrder(@RequestBody(required = false) CreateOrderRequest req)
            throws RazorpayException {

        Order order = createRazorpayOrder(req);

        // Convert to JSON
        JSONObject json = order.toJson();

        return ResponseEntity.ok(Map.of(
                "id", json.get("id"),
                "amount", json.get("amount"),
                "currency", json.get("currency"),
                "keyId", keyId   // 👈 OPTIONAL but VERY useful
        ));
    }

    private Order createRazorpayOrder(CreateOrderRequest req) throws RazorpayException {
        RazorpayClient client = new RazorpayClient(keyId, keySecret);
        long amount = (req != null && req.getAmount() != null) ? req.getAmount() : 50000L;
        String currency = (req != null && req.getCurrency() != null && !req.getCurrency().isBlank())
                ? req.getCurrency()
                : "INR";
        String receipt = (req != null && req.getReceipt() != null && !req.getReceipt().isBlank())
                ? req.getReceipt()
                : "txn_" + System.currentTimeMillis();

        JSONObject options = new JSONObject();
        options.put("amount", amount);
        options.put("currency", currency);
        options.put("receipt", receipt);
        return client.orders.create(options);
    }
}
