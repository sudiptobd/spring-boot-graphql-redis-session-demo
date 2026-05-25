package org.example.demoapp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ShopController {

    @GetMapping("/shop")
    public String shop() { return "shop OK (public)"; }

    @GetMapping("/orders")
    public String orders() { return "orders OK (employees)"; }

    @GetMapping("/payments")
    public String payments() { return "payments OK (finance only)"; }
}

