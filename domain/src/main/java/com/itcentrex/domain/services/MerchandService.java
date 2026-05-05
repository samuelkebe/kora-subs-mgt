package com.itcentrex.domain.services;


import com.itcentrex.domain.apiRequest.MailRequest;
import com.itcentrex.domain.ddd.DomaineService;
import com.itcentrex.domain.exceptions.BadRequestException;
import com.itcentrex.domain.exceptions.EntityAlreadyExistsException;
import com.itcentrex.domain.models.Utilisateur;
import com.itcentrex.domain.models.paySky.*;
import com.itcentrex.domain.ports.driver.MerchandPortDriver;
import com.itcentrex.domain.ports.driver.UtilisateurPortDriving;
import com.itcentrex.domain.ports.driving.MerchandPortDriving;
import com.itcentrex.domain.ports.driving.recipients.NotifyRecipient;
import com.itcentrex.domain.ports.driving.recipients.PaySkyRecipient;
import com.itcentrex.domain.requests.MerchantDetailRequest;
import com.itcentrex.domain.requests.MerchantRequest;
import com.itcentrex.domain.responses.MerchantSuccessResponse;
import com.itcentrex.domain.utils.AppUtils;
import com.itcentrex.domain.utils.RandomPasswordGenerator;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@DomaineService
public class MerchandService implements MerchandPortDriver {
	static List<String> uemoaCodesIso = List.of(
			"BEN",
			"BFA",
			"CIV",
			"GNB",
			"MLI",
			"NER",
			"SEN",
			"TGO");
	private final MerchandPortDriving merchandPortDriving;
	private final PaySkyRecipient paySkyRecipient;
	private final UtilisateurPortDriving utilisateurPortDriving;
	private final NotifyRecipient notifyRecipient;

	public MerchandService(MerchandPortDriving merchandPortDriving, PaySkyRecipient paySkyRecipient, UtilisateurPortDriving utilisateurPortDriving, NotifyRecipient notifyRecipient) {
		this.merchandPortDriving = merchandPortDriving;
		this.paySkyRecipient = paySkyRecipient;
		this.utilisateurPortDriving = utilisateurPortDriving;
		this.notifyRecipient = notifyRecipient;
	}

	private static void validateMerchant(MerchantRequest merchantRequest) {
		if (merchantRequest.getMerchantName() == null || merchantRequest.getMerchantName().isEmpty()) {
			throw new BadRequestException("Merchant's name is required");
		}

		if (merchantRequest.getBankId() == null) {
			throw new BadRequestException("Bank id is required");
		}

		if (merchantRequest.getAcquirerMerchantId() == null) {
			throw new BadRequestException("Acquired merchant id is required");
		}

		if (merchantRequest.getFullName() == null || merchantRequest.getFullName().isEmpty()) {
			throw new BadRequestException("Merchant's full name is required");
		}

		if (merchantRequest.getCategoryCodeId() == null || merchantRequest.getCategoryCodeId() < 0) {
			throw new BadRequestException("Merchant's category is required");
		}

		if (merchantRequest.getCountryId() == null || merchantRequest.getCountryId() < 0) {
			throw new BadRequestException("Merchant's country is required");
		}

		if (merchantRequest.getStateId() == null || merchantRequest.getStateId() < 0) {
			throw new BadRequestException("Merchant's state is required");
		}

		if (merchantRequest.getAddress1() == null || merchantRequest.getAddress1().isEmpty()) {
			throw new BadRequestException("Merchant's address is required");
		}

		if (merchantRequest.getContactPersonMobile() == null || merchantRequest.getContactPersonMobile().isEmpty()) {
			throw new BadRequestException("Merchant's contact mobile is required");
		}

	}

	private static void chekMerchantResponse(MerchantSuccessResponse merchandResponse) {
		if (merchandResponse.getMerchantId() == null && merchandResponse.getTerminalId() == null) {
			throw new BadRequestException("Merchant not created");
		}
	}

	private static Merchand buildMarchandToSave(MerchantRequest merchantRequest, MerchantSuccessResponse merchandResponse) {
		return new Merchand.Builder()
				.refMerchant(AppUtils.generateReference("MER-"))
				.address1(merchantRequest.getAddress1())
				.contactPersonMobile(merchantRequest.getContactPersonMobile())
				.email(merchantRequest.getEmail())
				.fullName(merchantRequest.getFullName())
				.merchantName(merchantRequest.getMerchantName())
				.acquirerMerchantId(merchantRequest.getAcquirerMerchantId())
				.bankId(merchantRequest.getBankId())
				.countryId(merchantRequest.getCountryId())
				.categoryCodeId(merchantRequest.getCategoryCodeId())
				.merchantId(merchandResponse.getMerchantId())
				.isQRLink(merchantRequest.getQRLink())
				.terminalId(merchandResponse.getTerminalId())
				.decryptedMerchantSecureKey(merchandResponse.getDecryptedMerchantSecureKey())
				.build();


	}

	private void envoyerAccesMarchand(String email, String password) {
		try {
			MailRequest mailRequest = new MailRequest();

			Map<String, String> messageParams = new HashMap<>();
			messageParams.put("{{LOGIN}}", email);
			messageParams.put("{{PASSWORD}}", password);
			mailRequest.setRecipients(new String[]{email});
			mailRequest.setObject("Bienvenue sur votre espace marchand.");
//            String content = "Bonjour,\n\n" +
//                    "Votre compte marchand a été créé avec succès. Voici vos informations de connexion :\n\n" +
//                    "Login : " + merchantRequest.getEmail() + "\n" +
//                    "Mot de passe : {{PASSWORD}}\n\n" + password +
//                    "Veuillez vous connecter à votre espace marchand pour gérer vos transactions et votre profil.\n\n" +
//                    "Cordialement,\n" +
//                    "L'équipe de support";
			String content = notifyRecipient.formatMail("enrolement-marchand.html", messageParams);
			mailRequest.setContent(content);
			if (content == null || content.isBlank()) {
				throw new RuntimeException("Le contenu du mail est vide ou le template est introuvable");
			}

			mailRequest.setContent(content);
			notifyRecipient.envoyerMail(mailRequest);
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Une erreur est survenue");
		}
	}

	@Override
	public void enrolerMarchand(MerchantRequest merchantRequest) {

		System.out.println("enrolerMarchand MerchantRequest  :::: " + merchantRequest);
		validateMerchant(merchantRequest);
		merchantRequest.setEnableTermsAndConditions(true);
		merchantRequest.setQRLink(true);
		merchantRequest.setGimEnabled(true);
		merchantRequest.setMerchantUserCanRefund(true);
		merchantRequest.setAcquirerMerchantId(UUID.randomUUID().toString());

		//On verifie que l'email existe
		Merchand merchandExist = merchandPortDriving.findByEmail(merchantRequest.getEmail());
		if (merchandExist != null)
			throw new EntityAlreadyExistsException("Un marchand existe déjà avec cet email");

		//On verifie que le merchant name existe
		Merchand merchandNameExist = merchandPortDriving.findBymerchantName(merchantRequest.getMerchantName());
		if (merchandNameExist != null)
			throw new EntityAlreadyExistsException("Un marchand existe déjà avec ce nom");

		// On appelle PaySky pour save le marchand
		MerchantSuccessResponse merchandResponse;
		try {
			merchandResponse = paySkyRecipient.createMerchandRequest(merchantRequest);
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur lors de la création du marchand chez PaySky");
		}

		System.out.println("merchandResponse :::: " + merchandResponse);
		if (merchandResponse != null && merchandResponse.getMerchantId() == null && !merchandResponse.getSuccess()) {
			String message = merchandResponse.getMessage();
			throw new BadRequestException(message);
		}

		// On construit le marchand et on l'enregistre
		assert merchandResponse != null;
		Merchand merchandSaved = merchandPortDriving.saveMerchand(
				buildMarchandToSave(merchantRequest, merchandResponse)
		);

		// On génère un mot de passe par defaut
		String password = RandomPasswordGenerator.generateDefault(8);

		// On construit l'user marchand et on l'enregistre
		Utilisateur userSave = utilisateurPortDriving.createUtilisateur(
				new Utilisateur.Builder()
						.login(merchandSaved.getEmail())
						.password(password)
						.refMerchent(merchandSaved.getRefMerchant())
						.isFisrtConnection(true)
						.build()
		);

		// On lui envoie ses accès
		envoyerAccesMarchand(userSave.getLogin(), password);

	}

	@Override
	public MerchandDetail getMerchantDetail(MerchantDetailRequest merchantDetailRequest) {
		return paySkyRecipient.getMerchantDetail(merchantDetailRequest);
	}

	@Override
	public List<CategoryCode> getCategoryCodes() {
		return paySkyRecipient.getCategoryCodes();
	}

	@Override
	public List<Coutries> getCountriesWithCities() {
		return paySkyRecipient.getCountriesWithCities()
				.stream()
				.filter(coutries -> uemoaCodesIso.contains(coutries.getIso()))
				.toList();
	}

	@Override
	public List<Bank> getBanks() {
		return paySkyRecipient.getBanks();
	}
}
