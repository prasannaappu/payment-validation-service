
package com.prasanna.pvs.validator;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Component;

import com.prasanna.pvs.dto.PaymentValidationRequest;

@Component
public class PaymentValidator {

    private static final Set<String> SUPPORTED_CURRENCIES =
            Set.of("INR", "USD", "EUR");

    private static final Set<String> SUPPORTED_PAYMENT_METHODS =
            Set.of("CARD", "UPI");

    public List<String> validate(PaymentValidationRequest request) {

        List<String> errors = new ArrayList<>();

        if (request == null) {
            errors.add("Payment request cannot be null");
            return errors;
        }

        if (request.getCustomerId() == null ||
                request.getCustomerId().isBlank()) {

            errors.add("Customer ID is required");
        }

        if (request.getAmount() == null ||
                request.getAmount().signum() <= 0) {

            errors.add("Amount must be greater than zero");
        }

        if (request.getCurrency() == null ||
                !SUPPORTED_CURRENCIES.contains(
                        request.getCurrency().toUpperCase())) {

            errors.add("Unsupported currency");
        }

        if (request.getPaymentMethod() == null ||
                !SUPPORTED_PAYMENT_METHODS.contains(
                        request.getPaymentMethod().toUpperCase())) {

            errors.add("Unsupported payment method");
        }

        if (request.getIdempotencyKey() == null ||
                request.getIdempotencyKey().isBlank()) {

            errors.add("Idempotency key is required");
        }

        return errors;
    }
}
