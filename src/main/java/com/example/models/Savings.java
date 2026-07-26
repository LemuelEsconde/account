package com.example.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Savings {

   private Long accountNumber;
   private String accountType;
   private BigDecimal availableBalance;
}
