package com.itcentrex.domain.services;

import com.itcentrex.domain.apiRequest.MailRequest;
import com.itcentrex.domain.ddd.DomaineService;
import com.itcentrex.domain.exceptions.BadRequestException;
import com.itcentrex.domain.exceptions.EntityNotExistsException;
import com.itcentrex.domain.models.OTP;
import com.itcentrex.domain.models.enums.StatutOtp;
import com.itcentrex.domain.models.paySky.Coutries;
import com.itcentrex.domain.models.paySky.Merchand;
import com.itcentrex.domain.ports.driver.OtpPort;
import com.itcentrex.domain.ports.driving.MerchandPortDriving;
import com.itcentrex.domain.ports.driving.OtpRepo;
import com.itcentrex.domain.ports.driving.recipients.NotifyRecipient;
import com.itcentrex.domain.ports.driving.recipients.PaySkyRecipient;
import com.itcentrex.domain.requests.SmsRequest;

import java.time.LocalDateTime;
import java.util.Map;

import static com.itcentrex.domain.utils.AppUtils.isValidEmail;
import static com.itcentrex.domain.utils.AppUtils.isValidTelephone;
import static com.itcentrex.domain.utils.SecureOtpGenerator.generateOtp;


@DomaineService
public class OTPService implements OtpPort {

    private static final int OTP_TEMPS_VALIDITE = 5;
    private final OtpRepo otpDriving;
    private final NotifyRecipient notifyRecipient;
    private final MerchandPortDriving merchandPortDriving;
    private final PaySkyRecipient paySkyRecipient;
    public OTPService(OtpRepo otpDriving, NotifyRecipient notifyRecipient, MerchandPortDriving merchandPortDriving, PaySkyRecipient paySkyRecipient) {
        this.otpDriving = otpDriving;
        this.notifyRecipient = notifyRecipient;
        this.merchandPortDriving = merchandPortDriving;
        this.paySkyRecipient = paySkyRecipient;
    }

    @Override
    public OTP genererSmsOtp(String numero) {
        System.out.println("--------------------------SMS----------------------");
        try {
            Merchand merchand = merchandPortDriving.findBycontactPersonMobile(numero);
            if (merchand == null) {
                throw new EntityNotExistsException("Aucun marchand trouvé avec ce numéro de téléphone" + numero);
            }
            String phone = merchand.getContactPersonMobile();
            boolean validTelephone = isValidTelephone(phone);
            if (!validTelephone) throw new BadRequestException("Numero invalide " + phone);
            LocalDateTime dateCreation = LocalDateTime.now();
            OTP otp = new OTP.Builder()
                    .statutOtp(StatutOtp.INITIE)
                    .numeroTelephoneRecepteur(phone)
                    .dateCreation(dateCreation)
                    .dateValidite(dateCreation.plusMinutes(OTP_TEMPS_VALIDITE))
                    .code(generateOtp(6))
                    .build();

            OTP otpSaved = otpDriving.genererUnOtp(otp);

            SmsRequest smsRequest = new SmsRequest();
            smsRequest.setMessage("Code de validation : " + otpSaved.getCode());
            smsRequest.setDestinataire(getCountryPhoneIndicator(merchand.getCountryId()) + phone);
//            System.out.println("SMS Request : " + smsRequest);
            boolean smsSent = notifyRecipient.envoyerSms(smsRequest);
            return otpSaved;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    private String getCountryPhoneIndicator(Integer countryId) {
        String countryPhoneIndicator = null;
        for (Coutries coutriesWithCity : paySkyRecipient.getCountriesWithCities()) {
            if (coutriesWithCity.getId().equals(countryId)) {
                countryPhoneIndicator = coutriesWithCity.getPhoneCode();
            }
        }
        return  countryPhoneIndicator;
    }

    @Override
    public OTP genererMailOtp(String email) {
        try {
            Merchand merchand = merchandPortDriving.findByEmail(email);
            if (merchand== null) {
                throw new EntityNotExistsException("Aucun marchand trouvé avec cette adresse mail" + email);
            }
            boolean validEmail = isValidEmail(merchand.getEmail());
            if (!validEmail)
                throw new BadRequestException("Email invalide " + email);

            LocalDateTime dateCreation = LocalDateTime.now();

            OTP otp = new OTP.Builder()
                    .statutOtp(StatutOtp.INITIE)
                    .adresseMailRecepteur(email)
                    .dateCreation(dateCreation)
                    .dateValidite(dateCreation.plusMinutes(OTP_TEMPS_VALIDITE))
                    .code(generateOtp(6))
                    .build();

            OTP otpSaved = otpDriving.genererUnOtp(otp);

            Map<String, String> params = Map.of("{{OTP_CODE}}", otpSaved.getCode(), "{{OTP_VALIDITY_MINUTES}}", String.valueOf(OTP_TEMPS_VALIDITE));

            MailRequest mailRequest = new MailRequest();
            mailRequest.setObject("Code de vérification");
            mailRequest.setRecipients(new String[]{email});
            mailRequest.setContent(notifyRecipient.formatMail("code-otp.html", params));
            notifyRecipient.envoyerMail(mailRequest);
            return otpSaved;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }


    @Override
    public boolean verifierOtp(String code) {
        OTP otp = otpDriving.getOtpByCode(code);
        if (otp == null) throw new BadRequestException("Otp invalide " + code);
        boolean isValidOtp = otp.getStatutOtp() == StatutOtp.INITIE || otp.getStatutOtp() == StatutOtp.ACTIVE && LocalDateTime.now().isBefore(otp.getDateValidite());
        if (isValidOtp) {
            otp.setStatutOtp(StatutOtp.UTILISE);
            otpDriving.updateOtp(otp);
        }
        if (!isValidOtp) throw new BadRequestException("Otp invalide " + code);
        return true;

    }

    @Override
    public void updateOtp(String code) {
        OTP otp1 = otpDriving.getOtpByCode(code);
        if (otp1 == null) throw new EntityNotExistsException("Impossible de mettre à jour un opt qui n'existe pas !");
        otp1.setStatutOtp(StatutOtp.UTILISE);
        otpDriving.updateOtp(otp1);
    }

    @Override
    public OTP genererOtp() {
        LocalDateTime dateCreation = LocalDateTime.now();
        OTP otp = new OTP.Builder()
                .statutOtp(StatutOtp.INITIE)
                .dateCreation(dateCreation)
                .dateValidite(dateCreation.plusMinutes(OTP_TEMPS_VALIDITE))
                .code(generateOtp(6))
                .build();
        return otpDriving.genererUnOtp(otp);
    }
}
