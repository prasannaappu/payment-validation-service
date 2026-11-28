
package com.prasanna.pvs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prasanna.pvs.model.PaymentValidation;

@Repository
public interface PaymentValidationRepository
        extends JpaRepository<PaymentValidation, Long> {

}
