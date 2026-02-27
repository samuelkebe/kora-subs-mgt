package com.itcentrex.adapters.responseModel;

import com.itcentrex.adapters.entites.MerchandEntity;
import lombok.*;

@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MerchantResponse {
  private   String refMerchant;
    private String bankMerchantAdminUserName;
    private String merchantName;
    private String fullName;
    private String address1;
    private String contactPersonMobile;
    private String email;
    private Integer categoryCodeId;
    private Integer countryId;
    private Integer stateId;
    private Integer bankId;
    private Integer settlementCurrency; // optional
    private String acquirerMerchantId;
    private Boolean isAggregator;
    private Boolean merchantUserCanRefund;
    private Boolean payLinkEnabled;
    private Boolean isQRLink;
    private Boolean gimEnabled;
    private Boolean enableTermsAndConditions;
    private String merchandId;
    private String terminalId;
    private String DecryptedMerchantSecureKey;

    public static MerchantResponse toResponse(MerchandEntity merchandEntity){
        return MerchantResponse.builder()
                .refMerchant(merchandEntity.getRefMerchant())
                .bankMerchantAdminUserName(merchandEntity.getBankMerchantAdminUserName())
                .merchantName(merchandEntity.getMerchantName())
                .fullName(merchandEntity.getFullName())
                .address1(merchandEntity.getAddress1())
                .contactPersonMobile(merchandEntity.getContactPersonMobile())
                .email(merchandEntity.getEmail())
                .categoryCodeId(merchandEntity.getCategoryCodeId())
                .countryId(merchandEntity.getCountryId())
                .stateId(merchandEntity.getStateId())
                .bankId(merchandEntity.getBankId())
                .settlementCurrency(merchandEntity.getSettlementCurrency())
                .acquirerMerchantId(merchandEntity.getAcquirerMerchantId())
                .isAggregator(merchandEntity.getIsAggregator())
                .merchantUserCanRefund(merchandEntity.getMerchantUserCanRefund())
                .payLinkEnabled(merchandEntity.getPayLinkEnabled())
                .isQRLink(merchandEntity.getIsQRLink())
                .gimEnabled(merchandEntity.getGimEnabled())
                .enableTermsAndConditions(merchandEntity.getEnableTermsAndConditions())
                .merchandId(merchandEntity.getMerchandId())
                .terminalId(merchandEntity.getTerminalId())
                .DecryptedMerchantSecureKey(merchandEntity.getDecryptedMerchantSecureKey())
                .build();
    }
}
