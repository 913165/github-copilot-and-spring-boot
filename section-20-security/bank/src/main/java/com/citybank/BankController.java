package com.citybank;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BankController {
    private final BankService bank;

    public BankController(BankService bank) {
        this.bank = bank;
    }

    @GetMapping("/accounts/{id}")
    public Account get(@PathVariable("id") long id, Authentication auth) {
        return bank.get(id, auth);
    }

    @PostMapping("/transfers")
    public ResponseEntity<Void> transfer(
        @Valid @RequestBody TransferRequest request,
        Authentication auth
    ) {
        bank.transfer(request, auth);
        return ResponseEntity.noContent().build();
    }
}
