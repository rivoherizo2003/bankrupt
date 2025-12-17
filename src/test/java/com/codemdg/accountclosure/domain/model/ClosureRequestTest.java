package com.codemdg.accountclosure.domain.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class ClosureRequestTest {

    @Test
    public void testAccountClosureShouldThrowExceptionWithoutCustomerConfirmation() {
        ClosureRequest closureRequest = new ClosureRequest.Builder("ACC001")
                .reason("fed up")
                .dataValidated(true)
                .customerConfirmed(false)
                .build();

        assertThrows(IllegalStateException.class, () -> {
            closureRequest.finalizeClosure();
        }, "Closing account should not be possible without customer confirmation");
    }

    @Test
    public void testAccountClosureShouldHaveClosedStatusIfConfirmedWithCustomer(){
        ClosureRequest closureRequestOk = new ClosureRequest.Builder("ACC002")
        .dataValidated(true)
        .reason("change mind")
        .customerConfirmed(true)
        .build();

        closureRequestOk.finalizeClosure();

        assertEquals("CLOSED", closureRequestOk.getStatus(), "AccountClosure should have CLOSED status if confirmed with customer");
    }
}
