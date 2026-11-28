
package com.prasanna.pvs.controller;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.prasanna.pvs.dto.PaymentValidationRequest;
import com.prasanna.pvs.dto.PaymentValidationResponse;
import com.prasanna.pvs.service.PaymentValidationService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v1/validations")
@Tag(
        name = "Payment Validation",
        description = "APIs for validating payment requests"
)
public class PaymentValidationController {

    private final PaymentValidationService paymentValidationService;

    public PaymentValidationController(
            PaymentValidationService paymentValidationService) {

        this.paymentValidationService = paymentValidationService;
    }

    @PostMapping
    @Operation(
            summary = "Validate a payment",
            description = "Validates customer details, amount, currency, payment method and idempotency key."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Payment validation successful"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Payment validation failed or request is invalid"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error"
            )
    })
    public ResponseEntity<PaymentValidationResponse> validatePayment(
            @Valid @RequestBody PaymentValidationRequest request) {

        PaymentValidationResponse response =
                paymentValidationService.validatePayment(request);

        if (!response.isValid()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(response);
        }

        return ResponseEntity.ok(response);
    }
}
