package com.itcentrex.adapters.ports.driving.impl;


import com.itcentrex.adapters.entites.MerchandEntity;
import com.itcentrex.adapters.ports.driving.repositories.MerchantEntityRepo;
import com.itcentrex.domain.models.paySky.Merchand;
import com.itcentrex.domain.ports.driving.MerchandPortDriving;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MerchandPortDrivingImpl implements MerchandPortDriving {
	@Autowired
	private MerchantEntityRepo merchantEntityRepo;


	@Override
	public Merchand saveMerchand(Merchand merchand) {
		return merchantEntityRepo.save(MerchandEntity.toEntity(merchand)).toDomain();
	}

	@Override
	public Merchand findByEmail(String email) {
		return merchantEntityRepo.findByEmail(email).map(MerchandEntity::toDomain).orElse(null);
	}

	@Override
	public Merchand findBymerchantName(String merchantName) {
		return merchantEntityRepo.findBymerchantName(merchantName).map(MerchandEntity::toDomain).orElse(null);
	}

	@Override
	public Merchand findByRefMerchant(String refMerchant) {
		return merchantEntityRepo.findByRefMerchant(refMerchant).map(MerchandEntity::toDomain).orElse(null);
	}

	@Override
	public Merchand findBycontactPersonMobile(String contactPersonMobile) {
		return merchantEntityRepo.findBycontactPersonMobile(contactPersonMobile).map(MerchandEntity::toDomain).orElse(null);
	}
}
