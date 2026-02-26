package com.itcentrex.adapters.ports.driving.repositories;

import com.itcentrex.adapters.entites.MerchandEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MerchantEntityRepo extends JpaRepository<MerchandEntity, Integer> {

    @Query("SELECT m From MerchandEntity m WHERE m.utilisateur.id = :userId")
    Optional<MerchandEntity> findByUserId(Integer userId);
}
