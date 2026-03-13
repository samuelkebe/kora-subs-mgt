package com.itcentrex.domain.ports.driving;


import com.itcentrex.domain.models.paySky.Merchand;

public interface MerchandPortDriving {

	Merchand saveMerchand(Merchand merchand);

	Merchand findByEmail(String email);
	Merchand findBymerchantName(String merchantName);
	Merchand findByRefMerchant(String refMerchant);
	Merchand findBycontactPersonMobile(String contactPersonMobile);
}
