package com.itcentrex.adapters.ports.driver.facades;


import com.itcentrex.adapters.config.AuthService;
import com.itcentrex.adapters.config.JwtAuthFilter;
import com.itcentrex.adapters.entites.UtilisateurEntity;
import com.itcentrex.adapters.requestModel.SignUpRequest;
import com.itcentrex.adapters.utils.RandomPasswordGenerator;
import com.itcentrex.domain.apiRequest.MailRequest;
import com.itcentrex.domain.models.Utilisateur;
import com.itcentrex.domain.models.paySky.Bank;
import com.itcentrex.domain.models.paySky.CategoryCode;
import com.itcentrex.domain.models.paySky.Coutries;
import com.itcentrex.domain.ports.driver.MerchandPortDriver;
import com.itcentrex.domain.requests.MerchantRequest;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@Slf4j
public class MarchandFacade {

	@Autowired
	private MerchandPortDriver merchandPortDriver;
	@Autowired
	private AuthService authService;
    @Autowired
    private NotifyFacade notifyFacade;

    private static final Logger log = LoggerFactory.getLogger(JwtAuthFilter.class);

	public void enrolerMarchand(MerchantRequest merchantRequest) {
		String enrolerMarchand = merchandPortDriver.enrolerMarchand(merchantRequest);
		if (enrolerMarchand != null) {
            String password = RandomPasswordGenerator.generateDefault(8);
			SignUpRequest signUpRequest = new SignUpRequest();
			signUpRequest.setLogin(merchantRequest.getEmail());
			signUpRequest.setPassword(password);
			signUpRequest.setRefMerchent(enrolerMarchand);
			authService.singup(signUpRequest);

            envoyerAccesMarchand(merchantRequest, password);

        }

	}

    private void envoyerAccesMarchand(MerchantRequest merchantRequest, String password) {
        try {
            MailRequest mailRequest = new MailRequest();

            Map<String, String> messageParams = new HashMap<>();
            messageParams.put("{{LOGIN}}", merchantRequest.getEmail());
            messageParams.put("{{PASSWORD}}", password);
            mailRequest.setRecipients(new String[]{merchantRequest.getEmail()});
            mailRequest.setObject("Bienvenue sur votre espace marchand.");
//            String content = "Bonjour,\n\n" +
//                    "Votre compte marchand a été créé avec succès. Voici vos informations de connexion :\n\n" +
//                    "Login : " + merchantRequest.getEmail() + "\n" +
//                    "Mot de passe : {{PASSWORD}}\n\n" + password +
//                    "Veuillez vous connecter à votre espace marchand pour gérer vos transactions et votre profil.\n\n" +
//                    "Cordialement,\n" +
//                    "L'équipe de support";
            String content = notifyFacade.formatMail("enrolement-marchand.html", messageParams);
            mailRequest.setContent(content);
            if (content == null || content.isBlank()) {
                throw new RuntimeException("Le contenu du mail est vide ou le template est introuvable");
            }

            mailRequest.setContent(content);
            notifyFacade.envoyerMail(mailRequest);
        } catch (Exception e) {
            e.printStackTrace();
           log.error(e.getMessage(),e);
            throw new RuntimeException("Une erreur est survenue");
        }
    }

    public List<Bank> getBanks(){
		return merchandPortDriver.getBanks();
	}

	public List<CategoryCode> getCategoryCodes() {
		return merchandPortDriver.getCategoryCodes();
    }

	public List<Coutries> getCountriesWithCities() {
		return merchandPortDriver.getCountriesWithCities();
	}
}
