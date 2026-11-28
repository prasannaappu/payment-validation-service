
package com.prasanna.pvs.dto;

import java.util.List;

public class PaymentValidationResponse {

    private boolean valid;

    private String message;

    private List<String> errors;

    public PaymentValidationResponse() {
    }

    public PaymentValidationResponse(
            boolean valid,
            String message,
            List<String> errors) {

        this.valid = valid;
        this.message = message;
        this.errors = errors;
    }

    public boolean isValid() {
        return valid;
    }

    public String getMessage() {
        return message;
    }

    public List<String> getErrors() {
        return errors;
    }

    public void setValid(boolean valid) {
        this.valid = valid;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setErrors(List<String> errors) {
        this.errors = errors;
    }
}
