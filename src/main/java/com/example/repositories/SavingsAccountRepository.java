package com.example.repositories;

import com.example.entities.SavingsAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SavingsAccountRepository extends JpaRepository<SavingsAccount,Long> {

    List<SavingsAccount> findByCustomerAccountCustomerNumber(Long customerNumber);
}
