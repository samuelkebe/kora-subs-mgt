package com.itcentrex.adapters.ports.driver.controller;


import com.itcentrex.adapters.ports.driver.apiException.ResponseApi;
import com.itcentrex.adapters.ports.driver.facades.PaymentFacade;
import com.itcentrex.adapters.requestModel.paySky.PayByCardRequest;
import com.itcentrex.adapters.requestModel.paySky.PayByQrCodeRequest;
import com.itcentrex.adapters.requestModel.paySky.RefundTransactionRequest;
import com.itcentrex.domain.requests.PayByCarteRequest;
import com.itcentrex.domain.requests.PayByQrRequest;
import com.itcentrex.domain.requests.RefundTransactionsRequest;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@Tag(name = "Gestion des paiements")

@RequestMapping("/api/v1")
@Slf4j
public class PaymentController {

    private PaymentFacade paymentFacade;

    @PostMapping("/payByCard")
    public ResponseEntity<ResponseApi> payByCard(@RequestBody PayByCardRequest payByCardRequest) {
        log.info("PayByCardRequest : {}", payByCardRequest);
        PayByCarteRequest domain = PayByCardRequest.toDomain(payByCardRequest);
        log.info("PayByCarteRequest domain : {}", domain);
        return new ResponseEntity<>(new ResponseApi("Success", HttpStatus.OK.value(), paymentFacade.payByCard(domain)), HttpStatus.OK);
    }

    @PostMapping("/payByQr")
    public ResponseEntity<ResponseApi> payByQr(@RequestBody PayByQrCodeRequest payByQrRequest) {
        log.info("payByQrRequest : {}", payByQrRequest);
        PayByQrRequest domain = PayByQrCodeRequest.toDomain(payByQrRequest);
        log.info("PayByQrRequest domain : {}", domain);
        return new ResponseEntity<>(new ResponseApi("Success", HttpStatus.OK.value(), paymentFacade.payByQr(domain)), HttpStatus.OK);
    }

    @PostMapping("/refundTransaction")
    public ResponseEntity<ResponseApi> refundTransaction(@RequestBody RefundTransactionRequest refundTransactionRequest) {
        log.info("RefundTransactionRequest : {}", refundTransactionRequest);
        RefundTransactionsRequest domain = RefundTransactionRequest.toDomain(refundTransactionRequest);
        log.info("RefundTransactionsRequest domain : {}", domain);
        paymentFacade.refundTransaction(domain);
        return new ResponseEntity<>(new ResponseApi("Success", HttpStatus.OK.value(), paymentFacade.refundTransaction(domain)), HttpStatus.OK);
    }
}
