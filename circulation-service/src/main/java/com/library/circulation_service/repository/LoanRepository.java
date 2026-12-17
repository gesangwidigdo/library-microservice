package com.library.circulation_service.repository;

import com.library.circulation_service.model.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {
    boolean existsByCopyIdAndReturnedAtIsNull(Long copyId);
}
