package com.banking;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BankingApplicationTest {

    @Test
    void bankingApplicationTest() {
        BankingApplication app = new BankingApplication();

        assertEquals(
            "Demo Account: XXXX1234",
            app.account()
        );

        assertEquals(
            "Demo Balance: Rs. 10000",
            app.balance()
        );
    }
}