package com.finance.dto;


import com.finance.enums.TransactionStatus;
import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Builder
public class TransactionResponse {
    private String transactionId;
    private BigDecimal amount;
    private String currency;
    private TransactionStatus status;
    private String message;
}
