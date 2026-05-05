package com.itcentrex.adapters.ports.driving.recipients;


import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.itcentrex.domain.models.paySky.Bank;
import com.itcentrex.domain.models.paySky.CategoryCode;
import com.itcentrex.domain.models.paySky.Coutries;

import com.itcentrex.domain.models.paySky.MerchandDetail;
import com.itcentrex.domain.ports.driving.recipients.PaySkyRecipient;
import com.itcentrex.domain.requests.*;
import com.itcentrex.domain.responses.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;


import java.util.List;
import java.util.Map;
import java.util.UUID;

@Slf4j
@Component
public class PaySkyRecipientImpl implements PaySkyRecipient {
	private final RestTemplate restTemplate = new RestTemplate();
	private final ObjectMapper objectMapper = new ObjectMapper()
			.registerModule(new JavaTimeModule())
			.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

	@Value("${paysky.url}")
	private String paySkyUrl;


	@Override
	public AuthResponse authentification() {
		try {
			String url = UriComponentsBuilder.fromHttpUrl(paySkyUrl)
					.path("/api/Auth/token")
					.toUriString();

			AuthRequest authRequest = new AuthRequest.Builder()
					.clientId("M78ZF3G8FBDQ042T")
					.clientSecret("AcLbdSJFs6rqi6uB8UKl2U3s4apjYhiC")
					.nonce(UUID.randomUUID().toString())
					.build();

			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
			HttpEntity<AuthRequest> request = new HttpEntity<>(authRequest, headers);

			ResponseEntity<Map<String, Object>> response = restTemplate.exchange(
					url,
					HttpMethod.POST,
					request,
					new ParameterizedTypeReference<Map<String, Object>>() {
					}
			);

            return objectMapper.convertValue(response.getBody(), AuthResponse.class);
		} catch (HttpServerErrorException | HttpClientErrorException e) {
			log.error("Erreur client :Code : {}, Message : {}", e.getStatusCode(), e.getMessage());
			throw e;
		}  catch (ResourceAccessException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Une erreur s'est produite lors de l'authentifcation.");
		}
	}

	@Override
	public MerchantSuccessResponse createMerchandRequest(MerchantRequest merchantRequest) {
		try {
			log.info("MerchantRequest : {}", merchantRequest);

			String accessToken = authentification().getAccessToken();

			String url = UriComponentsBuilder.fromHttpUrl(paySkyUrl)
					.path("/api/merchant/register")
					.toUriString();

			log.info("url : {}", url);

			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
			headers.setBearerAuth(accessToken);
			HttpEntity<MerchantRequest> request = new HttpEntity<>(merchantRequest, headers);

			ResponseEntity<Map<String, Object>> response = restTemplate.exchange(
					url,
					HttpMethod.POST,
					request,
					new ParameterizedTypeReference<Map<String, Object>>() {
					}
			);

            return objectMapper.convertValue(response.getBody(), MerchantSuccessResponse.class);
		} catch (HttpServerErrorException | HttpClientErrorException e) {
			log.error("Erreur client :Code : {}, Message : {}", e.getStatusCode(), e.getMessage());
			throw e;
		} catch (ResourceAccessException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Une erreur s'est produite lors de la création du marchand.");
		}
	}

	@Override
	public List<Coutries> getCountriesWithCities() {
		try {
			String accessToken = authentification().getAccessToken();

			String url = UriComponentsBuilder.fromHttpUrl(paySkyUrl)
					.path("/api/Merchant/MerchantCountriesWithCitiesLookUps")
					.toUriString();

			log.info("url : {}", url);

			HttpHeaders headers = new HttpHeaders();
			headers.setBearerAuth(accessToken);

			ResponseEntity<Map<String, Object>> response = restTemplate.exchange(
					url,
					HttpMethod.GET,
					new HttpEntity<>(headers),
					new ParameterizedTypeReference<Map<String, Object>>() {
					}
			);

			assert response.getBody() != null;
			List<Map<String, Object>> body = (List<Map<String, Object>>) response.getBody().get("countries");
			return body.stream().map(map -> objectMapper.convertValue(map, Coutries.class)).toList();
		} catch (HttpClientErrorException | HttpServerErrorException e) {
			e.printStackTrace();
			throw e;
		} catch (ResourceAccessException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur lors de la collecte des catégories de codes.");
		}
	}

	@Override
	public List<CategoryCode> getCategoryCodes() {

		try {
			String accessToken = authentification().getAccessToken();

			String url = UriComponentsBuilder.fromHttpUrl(paySkyUrl)
					.path("/api/Merchant/MerchantCategoryCodesLookUps")
					.toUriString();

			log.info("url : {}", url);



			HttpHeaders headers = new HttpHeaders();
			headers.setBearerAuth(accessToken);
			ResponseEntity<Map<String, Object>> response = restTemplate.exchange(
					url,
					HttpMethod.GET,
					new HttpEntity<>(headers),
					new ParameterizedTypeReference<Map<String, Object>>() {
					}
			);

			assert response.getBody() != null;
			List<Map<String, Object>> body = (List<Map<String, Object>>) response.getBody().get("merchantCategoryCodes");
			return body.stream().map(map -> objectMapper.convertValue(map, CategoryCode.class)).toList();
		} catch (HttpClientErrorException | HttpServerErrorException e) {
			e.printStackTrace();
			throw e;
		} catch (ResourceAccessException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur lors de la collecte des catégories de codes.");
		}
	}

	@Override
	public MerchandDetail getMerchantDetail(MerchantDetailRequest merchantDetailRequest) {
		try {
			log.info("MerchantDetailRequest : {}", merchantDetailRequest);

			String accessToken = authentification().getAccessToken();

			String url = UriComponentsBuilder.fromHttpUrl(paySkyUrl)
					.path("/api/Vpos/GetMerchantDetails")
					.toUriString();

			log.info("url : {}", url);

			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
			headers.setBearerAuth(accessToken);
			HttpEntity<MerchantDetailRequest> request = new HttpEntity<>(merchantDetailRequest, headers);

			ResponseEntity<Map<String, Object>> response = restTemplate.exchange(
					url,
					HttpMethod.POST,
					request,
					new ParameterizedTypeReference<Map<String, Object>>() {
					}
			);

			return objectMapper.convertValue(response.getBody(), MerchandDetail.class);
		} catch (HttpServerErrorException | HttpClientErrorException e) {
			log.error("Erreur client :Code : {}, Message : {}", e.getStatusCode(), e.getMessage());
			throw e;
		} catch (ResourceAccessException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Une erreur s'est produite lors de la collecte des détails du marchand.");
		}
    }

	@Override
	public List<Bank> getBanks() {
		try {
			String accessToken = authentification().getAccessToken();

			String url = UriComponentsBuilder.fromHttpUrl(paySkyUrl)
					.path("/api/Merchant/RetrieveBankLookups")
					.toUriString();

			log.info("url : {}", url);



			HttpHeaders headers = new HttpHeaders();
			headers.setBearerAuth(accessToken);
			ResponseEntity<Map<String, Object>> response = restTemplate.exchange(
					url,
					HttpMethod.GET,
					new HttpEntity<>(headers),
					new ParameterizedTypeReference<Map<String, Object>>() {
					}
			);

			assert response.getBody() != null;
			List<Map<String, Object>> body = (List<Map<String, Object>>) response.getBody().get("banks");
			return body.stream().map(map -> objectMapper.convertValue(map, Bank.class)).toList();
		} catch (HttpClientErrorException | HttpServerErrorException e) {
			e.printStackTrace();
			throw e;
		} catch (ResourceAccessException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Erreur lors de la collecte des banques.");
		}
	}


	@Override
	public PayByCardResponse payByCard(PayByCarteRequest payByCardRequest) {
		try {
			log.info("PayByCarteRequest : {}", payByCardRequest);
			String accessToken = authentification().getAccessToken();

			String url = UriComponentsBuilder.fromHttpUrl(paySkyUrl)
					.path("/api/Vpos/PayByCard")
					.toUriString();

			log.info("url : {}", url);

			HttpHeaders headers = new HttpHeaders();
			headers.setBearerAuth(accessToken);
			headers.setContentType(MediaType.APPLICATION_JSON);
			HttpEntity<PayByCarteRequest> request = new HttpEntity<>(payByCardRequest, headers);

			ResponseEntity<Map<String, Object>> response = restTemplate.exchange(
					url,
					HttpMethod.POST,
					request,
					new ParameterizedTypeReference<Map<String, Object>>() {
					}
			);

			assert response.getBody() != null;
			return objectMapper.convertValue(response.getBody(), PayByCardResponse.class);
		} catch (HttpServerErrorException | HttpClientErrorException e) {
			log.error("Erreur client :Code : {}, Message : {}", e.getStatusCode(), e.getMessage());
			throw e;
		} catch (ResourceAccessException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Une erreur s'est produite lors du paiement par carte. ");
		}
	}

	@Override
	public PayByQrResponse payByQrCode(PayByQrRequest payByQrRequest) {
		try {
			log.info("PayByQrRequest : {}", payByQrRequest);
			String accessToken = authentification().getAccessToken();
			String url = UriComponentsBuilder.fromHttpUrl(paySkyUrl)
					.path("/api/Vpos/PayByQR")
					.toUriString();

			log.info("url : {}", url);
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
			headers.setBearerAuth(accessToken);
			HttpEntity<PayByQrRequest> request = new HttpEntity<>(payByQrRequest, headers);

			ResponseEntity<Map<String, Object>> response = restTemplate.exchange(
					url,
					HttpMethod.POST,
					request,
					new ParameterizedTypeReference<Map<String, Object>>() {
					}
			);
			System.out.println("BODY::::" +response.getBody());
            return objectMapper.convertValue(response.getBody(), PayByQrResponse.class);
		} catch (HttpServerErrorException | HttpClientErrorException e) {
			log.error("Erreur client :Code : {}, Message : {}", e.getStatusCode(), e.getMessage());
			throw e;
		} catch (ResourceAccessException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Une erreur s'est produite lors du paiement par code QR");
		}
	}

	@Override
	public RefundTransactionResponse refundTransaction(RefundTransactionsRequest refundTransactionRequest) {
		try {
			log.info("RefundTransactionRequest : {}", refundTransactionRequest);

			String accessToken = authentification().getAccessToken();

			String url = UriComponentsBuilder.fromHttpUrl(paySkyUrl)
					.path("/api/Vpos/RefundTransaction")
					.toUriString();

			log.info("url : {}", url);

			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
			headers.setBearerAuth(accessToken);
			HttpEntity<RefundTransactionsRequest> request = new HttpEntity<>(refundTransactionRequest, headers);

			ResponseEntity<Map<String, Object>> response = restTemplate.exchange(
					url,
					HttpMethod.POST,
					request,
					new ParameterizedTypeReference<Map<String, Object>>() {
					}
			);

			assert response.getBody() != null;
			return objectMapper.convertValue(response.getBody(), RefundTransactionResponse.class);
		} catch (HttpServerErrorException | HttpClientErrorException e) {
			log.error("Erreur client :Code : {}, Message : {}", e.getStatusCode(), e.getMessage());
			throw e;
		} catch (ResourceAccessException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Une erreur s'est produite lors de l'extourne de la transaction.");
		}
	}

	@Override
	public FilterTransactionsResponse filterTransactions(FilterTransactionsRequest filterTransactionsRequest) {
		try {
			log.info("FilterTransactionsRequest : {}", filterTransactionsRequest);

			String accessToken = authentification().getAccessToken();

			String url = UriComponentsBuilder.fromHttpUrl(paySkyUrl)
					.path("/api/Vpos/FilterTransactions")
					.toUriString();

			log.info("url : {}", url);

			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);
			headers.setBearerAuth(accessToken);
			HttpEntity<FilterTransactionsRequest> request = new HttpEntity<>(filterTransactionsRequest, headers);

			ResponseEntity<Map<String, Object>> response = restTemplate.exchange(
					url,
					HttpMethod.POST,
					request,
					new ParameterizedTypeReference<Map<String, Object>>() {
					}
			);

			assert response.getBody() != null;
			return objectMapper.convertValue(response.getBody(), FilterTransactionsResponse.class);
		} catch (HttpServerErrorException | HttpClientErrorException e) {
			log.error("Erreur client :Code : {}, Message : {}", e.getStatusCode(), e.getMessage());
			throw e;
		} catch (ResourceAccessException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Une erreur s'est produite lors du filtre des transactions.");
		}
	}
}
