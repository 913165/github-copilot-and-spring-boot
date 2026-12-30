package com.citybank;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class BankService {
    private final AccountRepository accounts;

    public BankService(AccountRepository accounts) {
        this.accounts = accounts;
    }

    @Transactional(readOnly = true)
    @PreAuthorize("hasAnyRole('CUSTOMER', 'TELLER')")
    public Account get(long id, Authentication auth) {
        Account account = accounts.findById(id).orElseThrow(this::notFound);
        boolean teller = auth.getAuthorities().stream()
            .anyMatch(a -> a.getAuthority().equals("ROLE_TELLER"));
        if (!teller && !auth.getName().equals(account.getOwner())) {
            throw notFound();
        }
        return account;
    }

    @Transactional
    @PreAuthorize("hasRole('CUSTOMER') and !hasRole('TELLER')")
    public void transfer(TransferRequest request, Authentication auth) {
        long fromId = request.fromId();
        long toId = request.toId();
        long low = Math.min(fromId, toId);
        long high = Math.max(fromId, toId);

        Account first = accounts.lockById(low).orElseThrow(this::notFound);
        Account second = low == high ? first
            : accounts.lockById(high).orElseThrow(this::notFound);

        Account from = fromId == low ? first : second;
        Account to = toId == low ? first : second;
        if (!auth.getName().equals(from.getOwner())) {
            throw notFound();
        }
        from.take(request.amount());
        to.add(request.amount());
    }

    private ResponseStatusException notFound() {
        return new ResponseStatusException(HttpStatus.NOT_FOUND);
    }
}
