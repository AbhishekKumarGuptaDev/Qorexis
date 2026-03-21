package com.qorexis.qorexis.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

@RestController
@RequestMapping("/test")
public class TestController {

    @GetMapping("")
    public String home() {
        return "Qorexis Backend Running";
    }

    @GetMapping("/public")
    public String publicApi() {
        return "Public API working";
    }

    // @PreAuthorize("hasRole('USER')")
    // @GetMapping("/user")
    // public String userApi() {
    //     return "User access granted";
    // }

    // @PreAuthorize("hasRole('SELLER')")
    // @GetMapping("/seller")
    // public String sellerApi() {
    //     return "Seller access granted";
    // }

    // @PreAuthorize("hasRole('ADMIN')")
    // @GetMapping("/admin")
    // public String adminApi() {
    //     return "Admin access granted";
    // }
}