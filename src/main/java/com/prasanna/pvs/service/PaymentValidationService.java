
package com.prasanna.pvs.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.prasanna.pvs.dto.PaymentValidationRequest;
import com.prasanna.pvs.dto.PaymentValidationResponse;
import com.prasanna.pvs.model.PaymentValidation;
import com.prasanna.pvs.repository.PaymentValidationRepository;
import com.prasanna.pvs.validator.PaymentValidator;

@Service
public class PaymentValidationService {

    private final PaymentValidator paymentValidator;
    private final PaymentValidationRepository paymentValidationRepository;

    // Constructor injection
    public PaymentValidationService(
            PaymentValidator paymentValidator,
            PaymentValidationRepository paymentValidationRepository) {

        this.paymentValidator = paymentValidator;
        this.paymentValidationRepository = paymentValidationRepository;
    }

    public PaymentValidationResponse validatePayment(
            PaymentValidationRequest request) {

        // Step 1: Validate the payment request
        List<String> errors = paymentValidator.validate(request);

        // Step 2: Check whether validation was successful
        boolean isValid = errors.isEmpty();

        // Step 3: Save the request if it is not null
        if (request != null) {

            PaymentValidation validation = new PaymentValidation();

            validation.setCustomerId(request.getCustomerId());
            validation.setAmount(request.getAmount());
            validation.setCurrency(request.getCurrency());
            validation.setPaymentMethod(request.getPaymentMethod());
            validation.setIdempotencyKey(request.getIdempotencyKey());
            validation.setValid(isValid);

            paymentValidationRepository.save(validation);
        }

        // Step 4: Prepare the response message
        String message = isValid
                ? "Payment validation successful"
                : "Payment validation failed";

        // Step 5: Return the validation response
        return new PaymentValidationResponse(
                isValid,
                message,
                errors
        );
    }
}
