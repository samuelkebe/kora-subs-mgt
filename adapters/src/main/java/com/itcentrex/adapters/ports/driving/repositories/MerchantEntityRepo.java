package com.itcentrex.adapters.ports.driving.repositories;

import com.itcentrex.adapters.entites.MerchandEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MerchantEntityRepo extends JpaRepository<MerchandEntity, Integer> {
}
