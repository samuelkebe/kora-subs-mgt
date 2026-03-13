package com.itcentrex.domain.services;

import com.itcentrex.domain.apiRequest.MailRequest;
import com.itcentrex.domain.ddd.DomaineService;
import com.itcentrex.domain.exceptions.BadRequestException;
import com.itcentrex.domain.exceptions.EntityNotExistsException;
import com.itcentrex.domain.models.OTP;
import com.itcentrex.domain.models.enums.StatutOtp;
import com.itcentrex.domain.ports.driver.OtpPort;
import com.itcentrex.domain.ports.driving.OtpRepo;
import com.itcentrex.domain.ports.driving.recipients.NotifyRecipient;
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
    public OTPService(OtpRepo otpDriving, NotifyRecipient notifyRecipient) {
        this.otpDriving = otpDriving;
        this.notifyRecipient = notifyRecipient;
    }

    @Override
    public OTP genererSmsOtp(String destinataire) {
        System.out.println("--------------------------SMS----------------------");
        try {
            boolean validTelephone = isValidTelephone(destinataire);
            if (!validTelephone) throw new BadRequestException("Numero invalide " + destinataire);
            LocalDateTime dateCreation = LocalDateTime.now();
            OTP otp = new OTP.Builder()
                    .statutOtp(StatutOtp.INITIE)
                    .adresseMailRecepteur(destinataire)
                    .dateCreation(dateCreation)
                    .dateValidite(dateCreation.plusMinutes(OTP_TEMPS_VALIDITE))
                    .code(generateOtp(6))
                    .build();

            OTP otpSaved = otpDriving.genererUnOtp(otp);

            SmsRequest smsRequest = new SmsRequest();
            smsRequest.setMessage("Code de validation : " + otpSaved.getCode());
            smsRequest.setDestinataire(225 + destinataire);
//            System.out.println("SMS Request : " + smsRequest);
            boolean smsSent = notifyRecipient.envoyerSms(smsRequest);
            return otpSaved;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public OTP genererMailOtp(String destinataire) {
        try {
            boolean validEmail = isValidEmail(destinataire);
            if (!validEmail)
                throw new BadRequestException("Email invalide " + destinataire);

            LocalDateTime dateCreation = LocalDateTime.now();

            OTP otp = new OTP.Builder()
                    .statutOtp(StatutOtp.INITIE)
                    .adresseMailRecepteur(destinataire)
                    .dateCreation(dateCreation)
                    .dateValidite(dateCreation.plusMinutes(OTP_TEMPS_VALIDITE))
                    .code(generateOtp(6))
                    .build();

            OTP otpSaved = otpDriving.genererUnOtp(otp);

            Map<String, String> params = Map.of("{{OTP_CODE}}", otpSaved.getCode(), "{{OTP_VALIDITY_MINUTES}}", String.valueOf(OTP_TEMPS_VALIDITE));

            MailRequest mailRequest = new MailRequest();
            mailRequest.setObject("Code de vérification");
            mailRequest.setRecipients(new String[]{destinataire});
            mailRequest.setContent(notifyRecipient.formatMail("code-otp.html", params));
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
