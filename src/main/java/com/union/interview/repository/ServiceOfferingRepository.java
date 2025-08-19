package com.union.interview.repository;

import com.union.interview.entity.ServiceOffering;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ServiceOfferingRepository extends JpaRepository<ServiceOffering, Long> {
    Optional<ServiceOffering> findByCode(String code);
}