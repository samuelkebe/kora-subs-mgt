package com.itcentrex.adapters.entites;
import com.itcentrex.domain.models.paySky.Merchand;
import jakarta.persistence.*;
import lombok.*;
@Setter
@Getter
@Entity
@NoArgsConstructor
@Builder
@AllArgsConstructor
@Table(name = "Marchand")
public class MerchandEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	@Column(length = 50)
	private  String refMerchant;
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
	@ManyToOne
	private UtilisateurEntity utilisateur;
	public static MerchandEntity toEntity(Merchand merchand) {
		return MerchandEntity.builder()
				.id(merchand.getId())
				.refMerchant(merchand.getRefMerchant())
				.bankId(merchand.getBankId())
				.merchantName(merchand.getMerchantName())
				.fullName(merchand.getFullName())
				.categoryCodeId(merchand.getCategoryCodeId())
				.countryId(merchand.getCountryId())
				.stateId(merchand.getStateId())
				.address1(merchand.getAddress1())
				.contactPersonMobile(merchand.getContactPersonMobile())
				.email(merchand.getEmail())
				.merchandId(merchand.getMerchantId())
				.terminalId(merchand.getTerminalId())
				.DecryptedMerchantSecureKey(merchand.getDecryptedMerchantSecureKey())
				.utilisateur(merchand.getUtilisateur() == null ? null : UtilisateurEntity.toEntity(merchand.getUtilisateur()))
				.build();
	}

	public Merchand toDomain() {
		return new Merchand.Builder()
				.id(id)
				.bankId(bankId)
				.refMerchant(refMerchant)
				.merchantName(merchantName)
				.fullName(fullName)
				.categoryCodeId(categoryCodeId)
				.countryId(countryId)
				.stateId(stateId)
				.address1(address1)
				.contactPersonMobile(contactPersonMobile)
				.email(email)
				.merchantId(merchandId)
				.terminalId(terminalId)
				.decryptedMerchantSecureKey(DecryptedMerchantSecureKey)
				.utilisateur(utilisateur.toDomain())
				.build();
	}
}
