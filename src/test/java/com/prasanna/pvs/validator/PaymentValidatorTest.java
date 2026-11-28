package com.prasanna.pvs.validator;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.prasanna.pvs.dto.PaymentValidationRequest;

class PaymentValidatorTest {

    private final PaymentValidator validator = new PaymentValidator();

    @Test
    void shouldAcceptValidPaymentRequest() {

        PaymentValidationRequest request =
                new PaymentValidationRequest(
                        "CUST1001",
                        new BigDecimal("1500.00"),
                        "INR",
                        "UPI",
                        "PAY-REQ-1001"
                );

        List<String> errors = validator.validate(request);

        assertTrue(errors.isEmpty());
    }

    @Test
    void shouldRejectInvalidPaymentRequest() {

        PaymentValidationRequest request =
                new PaymentValidationRequest(
                        "",
                        new BigDecimal("-500"),
                        "XYZ",
                        "BITCOIN",
                        ""
                );

        List<String> errors = validator.validate(request);

        assertEquals(5, errors.size());
    }

    @Test
    void shouldRejectNullPaymentRequest() {

        List<String> errors = validator.validate(null);

        assertEquals(1, errors.size());

        assertEquals(
                "Payment request cannot be null",
                errors.get(0)
        );
    }
}