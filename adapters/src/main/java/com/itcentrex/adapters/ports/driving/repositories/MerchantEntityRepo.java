package com.itcentrex.adapters.ports.driving.repositories;

import aj.org.objectweb.asm.commons.Remapper;
import com.itcentrex.adapters.entites.MerchandEntity;
import com.itcentrex.domain.models.paySky.Merchand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MerchantEntityRepo extends JpaRepository<MerchandEntity, Integer> {

    Optional<MerchandEntity> findByRefMerchant(String refMerchant);

	Optional<MerchandEntity> findByEmail(String email);

    Optional<MerchandEntity> findBycontactPersonMobile(String contactPersonMobile);

    Optional<MerchandEntity> findBymerchantName(String merchantName);
}
