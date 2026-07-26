package com.example.controllers;

import com.example.exceptions.DefaultException;
import com.example.models.ErrorResponse;
import com.example.models.InquiryResponse;
import com.example.services.AccountInquiryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/v1/")
public class AccountInquiryController {

    private final AccountInquiryService accountInquiryService;

    @GetMapping("account/{customerNumber}")
    public ResponseEntity<Object> customerInquiry(@PathVariable Long customerAccountNumber) throws DefaultException {
        Object response = accountInquiryService.getCustomerInformation(customerAccountNumber);

        if(response instanceof InquiryResponse){
            int statusCode = ((InquiryResponse) response).getTransactionStatusCode();
            return  ResponseEntity.status(statusCode).body(response);
        }
        ErrorResponse errorResponse = (ErrorResponse) response;
        return ResponseEntity.status(errorResponse.getTransactionStatusCode()).body(errorResponse);
    }
}
