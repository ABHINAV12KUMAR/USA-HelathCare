package com.claimsservice.controller;


import com.claimsservice.model.Claim;
import com.claimsservice.service.ClaimsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/claims")
public class ClaimsController {

    private final ClaimsService service;

    public ClaimsController(ClaimsService service) {
        this.service = service;
    }

    @PostMapping("/submit")
    public ResponseEntity<Claim> submit(@RequestBody Claim claim) {
        return ResponseEntity.ok(service.submitClaim(claim));
    }

    @GetMapping("/{claimNumber}")
    public ResponseEntity<Claim> getClaim(@PathVariable String claimNumber) {
        return ResponseEntity.ok(service.getClaimByNumber(claimNumber));
    }

    @PutMapping("/update-status")
    public ResponseEntity<Claim> updateStatus(
            @RequestParam String claimNumber,
            @RequestParam String status,
            @RequestParam String remarks) {
        return ResponseEntity.ok(service.updateClaimStatus(claimNumber, status, remarks));
    }
}
