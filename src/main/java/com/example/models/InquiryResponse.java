package com.example.models;


import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class InquiryResponse {

    private Long customerNumber;
    private String customerName;
    private String customerMobile;
    private String customerEmail;
    private String address1;
    private String address2;
    private List<Savings> savings;
    private int transactionStatusCode;
    private String transactionStatusDescription;
}
