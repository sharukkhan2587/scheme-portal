package com.saruk.schemeportal;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SchemeRepository extends JpaRepository<SchemeApplication, Long> {

    List<SchemeApplication> findByNameContainingIgnoreCase(String name);

    List<SchemeApplication> findByEmailContainingIgnoreCase(String email);

    long countByStatus(String status);

    SchemeApplication findByApplicationId(String applicationId);

}