package com.pethotel;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@Import(SelfCallTest.OwnLittleService.class)
class SelfCallTest {
    @Autowired
    OwnLittleService service;

    @Test
    void aCallFromOutsideHasATransaction() {
        assertTrue(service.inner());
    }

    @Test
    void aCallFromTheSameClassHasNoTransaction() {
        assertFalse(service.outer());
    }

    @Component
    static class OwnLittleService {
        public boolean outer() {
            return inner();
        }

        @Transactional
        public boolean inner() {
            return TransactionSynchronizationManager.isActualTransactionActive();
        }
    }
}
