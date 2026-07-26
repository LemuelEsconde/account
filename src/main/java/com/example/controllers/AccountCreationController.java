package com.example.controllers;


import com.example.models.AccountRequest;
import com.example.models.AccountResponse;
import com.example.models.ErrorResponse;
import com.example.services.AccountCreationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/v1/")
public class AccountCreationController {

    private final AccountCreationService accountCreationService;

    @PostMapping("account")
    public ResponseEntity<Object> createAccount(@Valid @RequestBody AccountRequest request) {
        Object response = accountCreationService.saveAccount(request);

        if(response instanceof AccountResponse) {
            int statusCode = ((AccountResponse) response).getTransactionStatusCode();
            return ResponseEntity.status(statusCode).body(response);
        }

        ErrorResponse errorResponse = (ErrorResponse) response;
        return ResponseEntity.status(errorResponse.getTransactionStatusCode()).body(response);
    }

}
