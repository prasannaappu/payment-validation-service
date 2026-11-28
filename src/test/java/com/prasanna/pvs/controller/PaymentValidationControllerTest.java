
package com.prasanna.pvs.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.prasanna.pvs.dto.PaymentValidationRequest;
import com.prasanna.pvs.dto.PaymentValidationResponse;
import com.prasanna.pvs.exception.GlobalExceptionHandler;
import com.prasanna.pvs.service.PaymentValidationService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class PaymentValidationControllerTest {

    private MockMvc mockMvc;
    private PaymentValidationService paymentValidationService;
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        paymentValidationService = mock(PaymentValidationService.class);
        objectMapper = new ObjectMapper();

        PaymentValidationController controller =
                new PaymentValidationController(paymentValidationService);

        LocalValidatorFactoryBean validator =
                new LocalValidatorFactoryBean();
        validator.afterPropertiesSet();

        mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .setControllerAdvice(new GlobalExceptionHandler())
                .setValidator(validator)
                .build();
    }

    @Test
    void shouldReturn200ForValidPayment() throws Exception {

        PaymentValidationRequest request =
                new PaymentValidationRequest(
                        "CUST1001",
                        new java.math.BigDecimal("1000.00"),
                        "INR",
                        "UPI",
                        "PAY-1001"
                );

        when(paymentValidationService.validatePayment(any()))
                .thenReturn(new PaymentValidationResponse(
                        true,
                        "Payment validation successful",
                        java.util.List.of()
                ));

        mockMvc.perform(post("/api/v1/validations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk());

        verify(paymentValidationService, times(1))
                .validatePayment(any());
    }

    @Test
    void shouldReturn400ForInvalidPayment() throws Exception {

        PaymentValidationRequest request =
                new PaymentValidationRequest(
                        "CUST1002",
                        new java.math.BigDecimal("-500.00"),
                        "INR",
                        "UPI",
                        "PAY-1002"
                );

        mockMvc.perform(post("/api/v1/validations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());

        verify(paymentValidationService, never())
                .validatePayment(any());
    }

    @Test
    void shouldReturn400ForMalformedJson() throws Exception {

        mockMvc.perform(post("/api/v1/validations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{invalid-json}"))
                .andExpect(status().isBadRequest());
    }
}
