package com.example.models;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AccountResponse {

    private Long customerNumber;

    private int transactionStatusCode;

    private String transactionStatusDescription;
}
