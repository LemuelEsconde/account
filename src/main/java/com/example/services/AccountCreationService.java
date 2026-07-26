package com.example.services;

import com.example.entities.CustomerAccount;
import com.example.entities.SavingsAccount;
import com.example.models.AccountRequest;
import com.example.models.AccountResponse;
import com.example.models.AccountType;
import com.example.models.ErrorResponse;
import com.example.repositories.CustomerAccountRepository;
import com.example.repositories.SavingsAccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.CREATED;

@RequiredArgsConstructor
@Service
public class AccountCreationService {

    private final CustomerAccountRepository accountRepository;
    private final SavingsAccountRepository savingsAccountRepository;

    public Object saveAccount(AccountRequest request) {
        try {
            CustomerAccount acc = CustomerAccount.builder()
                    .customerName(request.getCustomerName())
                    .customerMobile(request.getCustomerMobile())
                    .customerEmail(request.getCustomerEmail())
                    .address1(request.getAddress1())
                    .address2(request.getAddress2())
                    .build();

            CustomerAccount saveAcc =  accountRepository.save(acc);
            if(AccountType.S == request.getAccountType()) {
                SavingsAccount savingsAccount = SavingsAccount.builder()
                        .accountType(String.valueOf(request.getAccountType()))
                        .availableBalance(BigDecimal.ZERO)
                        .customerAccount(saveAcc)
                        .build();
                savingsAccountRepository.save(savingsAccount);
            }
            return AccountResponse.builder()
                    .customerNumber(saveAcc.getCustomerNumber())
                    .transactionStatusCode(CREATED.value())
                    .transactionStatusDescription("Customer account created.")
                    .build();
        }catch (Exception e){
            return ErrorResponse.builder()
                    .transactionStatusCode(BAD_REQUEST.value())
                    .transactionStatusDescription(e.getMessage())
                    .build();
        }
    }
}
