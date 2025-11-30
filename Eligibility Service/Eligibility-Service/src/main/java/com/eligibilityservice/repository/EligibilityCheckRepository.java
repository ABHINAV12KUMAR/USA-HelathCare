package com.eligibilityservice.repository;


import com.eligibilityservice.model.EligibilityCheck;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EligibilityCheckRepository extends JpaRepository<EligibilityCheck, Long> {
}
