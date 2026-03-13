package com.itcentrex.adapters.ports.driving.repositories;

import com.itcentrex.adapters.entites.OTPEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OtpRepository extends JpaRepository<OTPEntity,Integer> {

    OTPEntity findByCode(String code);
}
