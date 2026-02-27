package com.itcentrex.adapters.ports.driver.facades;


import com.itcentrex.adapters.config.AuthService;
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
            mailRequest.setRecipients(new String[]{merchantRequest.getEmail()});
            mailRequest.setObject("ACCESS GIMPAY PRO");
            mailRequest.setContent(notifyFacade.formatMail("enrolement-marchand.html", messageParams));
            notifyFacade.envoyerMail(mailRequest);
        } catch (Exception e) {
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
