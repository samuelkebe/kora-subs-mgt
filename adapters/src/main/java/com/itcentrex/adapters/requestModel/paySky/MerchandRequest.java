package com.itcentrex.adapters.requestModel.paySky;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.itcentrex.domain.requests.MerchantRequest;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class MerchandRequest {
	private Integer bankId;
	private String merchantName;
	private String fullName;
	private String address1;
	private String contactPersonMobile;
	private String email;
	private Integer categoryCodeId;
	private Integer countryId;
	private Integer stateId;
	private String acquirerMerchantId;
	private Boolean isAggregator;
	private Boolean merchantUserCanRefund;
	private Boolean payLinkEnabled;
	private Boolean isQRLink;
	private Boolean gimEnabled;
	private Boolean enableTermsAndConditions;
	public static MerchantRequest toDomain(MerchandRequest request) {
		return new MerchantRequest.Builder()
				.bankId(request.getBankId())
				.merchantName(request.getMerchantName())
				.fullName(request.getFullName())
				.address1(request.getAddress1())
				.contactPersonMobile(request.getContactPersonMobile())
				.email(request.getEmail())
				.categoryCodeId(request.getCategoryCodeId())
				.countryId(request.getCountryId())
				.stateId(request.getStateId())
				.acquirerMerchantId(request.getAcquirerMerchantId())
				.isAggregator(request.getIsAggregator())
				.merchantUserCanRefund(request.getMerchantUserCanRefund())
				.payLinkEnabled(request.getPayLinkEnabled())
				.isQRLink(request.getIsQRLink())
				.gimEnabled(request.getGimEnabled())
				.enableTermsAndConditions(request.getEnableTermsAndConditions())
				.build();
	}}
