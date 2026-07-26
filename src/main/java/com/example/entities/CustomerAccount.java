package com.example.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "customer_accounts")
public class CustomerAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerNumber;

    @Column(name = "customerName", length = 50, unique = true)
    private String customerName;

    @Column(name = "customerMobile", length = 20)
    private String customerMobile;

    @Column(name = "customerEmail", length = 50)
    private String customerEmail;

    @Column(length = 100)
    private String address1;

    @Column(length = 100)
    private String address2;

}
