package com.example.models;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountRequest {

    @NotBlank(message = "Customer name is required.")
    @Size(max = 50)
    private String customerName;

    @NotBlank(message = "Customer mobile is required.")
    @Size(max = 20)
    private String customerMobile;

    @NotBlank(message = "Customer email is required.")
    @Email(message = "Invalid email format.")
    @Size(max = 50)
    private String customerEmail;

    @NotBlank(message = "Address 1 is required.")
    @Size(max = 100)
    private String  address1;

    @Size(max = 100)
    private String  address2;

    @NotNull(message = "Account Type is required.")
    private AccountType accountType;
}
