package com.itcentrex.adapters.entites;


import com.itcentrex.domain.models.OTP;
import com.itcentrex.domain.models.enums.StatutOtp;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table(name = "otp")
public class OTPEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private LocalDateTime dateValidite;
    private LocalDateTime dateCreation;
    @Enumerated(EnumType.STRING)
    private StatutOtp statutOtp;
    private String code;
    private String numeroTelephoneRecepteur;
    private String adresseMailRecepteur;

    public static OTPEntity toEntity(OTP otp){
        return new OTPEntityBuilder()
                .id(otp.getId())
                .code(otp.getCode())
                .dateCreation(otp.getDateCreation())
                .dateValidite(otp.getDateValidite())
                .statutOtp(otp.getStatutOtp())
                .adresseMailRecepteur(otp.getAdresseMailRecepteur())
                .numeroTelephoneRecepteur(otp.getNumeroTelephoneRecepteur())
                .build();
    }

    public OTP toDomain(){
        return new OTP.Builder()
                .code(code)
                .id(id)
                .statutOtp(statutOtp)
                .dateCreation(dateCreation)
                .dateValidite(dateValidite)
                .adresseMailRecepteur(adresseMailRecepteur)
                .numeroTelephoneRecepteur(numeroTelephoneRecepteur)
                .build();
    }
}
