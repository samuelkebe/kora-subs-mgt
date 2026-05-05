package com.itcentrex.adapters.requestModel.paySky;

import com.itcentrex.domain.requests.FilterTransactionsRequest;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class FilterTransactionRequest {
    private String merchantId;
    private String merchantReference;
    private String terminalId;
    private String displayLength;
    private String displayStart;
    private String dateFrom;
    private String dateTo;


    public static FilterTransactionsRequest toDomain (FilterTransactionRequest filterTransactionRequest) {
        return new FilterTransactionsRequest.Builder()
                .merchantId(filterTransactionRequest.getMerchantId())
                .merchantReference(filterTransactionRequest.getMerchantReference())
                .terminalId(filterTransactionRequest.getTerminalId())
                .displayLength(filterTransactionRequest.getDisplayLength())
                .displayStart(filterTransactionRequest.getDisplayStart())
                .dateFrom(filterTransactionRequest.getDateFrom())
                .dateTo(filterTransactionRequest.getDateTo())
                .build();
    }
}
