
package com.prasanna.pvs.service;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.prasanna.pvs.dto.PaymentValidationRequest;
import com.prasanna.pvs.dto.PaymentValidationResponse;
import com.prasanna.pvs.model.PaymentValidation;
import com.prasanna.pvs.repository.PaymentValidationRepository;
import com.prasanna.pvs.validator.PaymentValidator;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PaymentValidationServiceTest {

    private PaymentValidator paymentValidator;
    private PaymentValidationRepository paymentValidationRepository;
    private PaymentValidationService paymentValidationService;

    @BeforeEach
    void setUp() {
        paymentValidator = new PaymentValidator();
        paymentValidationRepository =
                mock(PaymentValidationRepository.class);

        paymentValidationService = new PaymentValidationService(
                paymentValidator,
                paymentValidationRepository
        );
    }

    @Test
    void shouldSaveValidPayment() {

        PaymentValidationRequest request =
                new PaymentValidationRequest(
                        "CUST1001",
                        new BigDecimal("1000.00"),
                        "INR",
                        "UPI",
                        "PAY-1001"
                );

        PaymentValidationResponse response =
                paymentValidationService.validatePayment(request);

        assertTrue(response.isValid());
        assertEquals("Payment validation successful",
                response.getMessage());

        verify(paymentValidationRepository, times(1))
                .save(any(PaymentValidation.class));
    }

    @Test
    void shouldSaveBusinessInvalidPayment() {

        PaymentValidationRequest request =
                new PaymentValidationRequest(
                        "CUST1002",
                        new BigDecimal("1000.00"),
                        "XYZ",
                        "UPI",
                        "PAY-1002"
                );

        PaymentValidationResponse response =
                paymentValidationService.validatePayment(request);

        assertFalse(response.isValid());

        verify(paymentValidationRepository, times(1))
                .save(any(PaymentValidation.class));
    }

    @Test
    void shouldNotSaveNullRequest() {

        PaymentValidationResponse response =
                paymentValidationService.validatePayment(null);

        assertFalse(response.isValid());

        verify(paymentValidationRepository, never())
                .save(any(PaymentValidation.class));
    }
}
