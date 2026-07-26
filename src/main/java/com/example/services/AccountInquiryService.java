package com.example.services;

import com.example.entities.CustomerAccount;
import com.example.entities.SavingsAccount;
import com.example.exceptions.CustomerNotFoundException;
import com.example.exceptions.DefaultException;
import com.example.models.AccountType;
import com.example.models.ErrorResponse;
import com.example.models.InquiryResponse;
import com.example.models.Savings;
import com.example.repositories.CustomerAccountRepository;
import com.example.repositories.SavingsAccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class AccountInquiryService {

    private final CustomerAccountRepository  customerAccountRepository;
    private final SavingsAccountRepository savingsAccountRepository;

     public Object getCustomerInformation(Long customerNumber) throws DefaultException {
         CustomerAccount customerAccount = customerAccountRepository.findById(customerNumber)
                 .stream().findFirst().orElseThrow(() -> new CustomerNotFoundException("Customer Not Found."));

         List<SavingsAccount> savingsAccounts = savingsAccountRepository.findByCustomerAccountCustomerNumber(customerNumber);
         return InquiryResponse.builder()
                 .customerNumber(customerAccount.getCustomerNumber())
                 .customerName(customerAccount.getCustomerName())
                 .customerMobile(customerAccount.getCustomerMobile())
                 .customerEmail(customerAccount.getCustomerEmail())
                 .address1(customerAccount.getAddress1())
                 .address2(customerAccount.getAddress2())
                 .savings(savingsAccounts.stream().map(savingsAccount -> {
                     String accountType = "Savings";
                     BigDecimal availableBalance = savingsAccount.getAvailableBalance();
                     if(String.valueOf(AccountType.C).equals(savingsAccount.getAccountType())){
                        accountType = "Checking";
                        availableBalance = BigDecimal.ZERO;
                     }
                     return Savings.builder()
                             .accountNumber(savingsAccount.getAccountNumber())
                             .accountType(accountType)
                             .availableBalance(availableBalance)
                             .build();
                 }).collect(Collectors.toList()))
                 .build();
     }
}
