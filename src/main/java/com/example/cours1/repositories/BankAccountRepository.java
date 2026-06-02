package com.example.cours1.repositories;

import com.example.cours1.entities.BankAccount;
import com.example.cours1.enums.AccountType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

import java.util.List;

@RepositoryRestResource
public interface BankAccountRepository extends JpaRepository<BankAccount, String> {

    // bankAccounts/search/byType?t=CURRENT_ACCOUNT
    // param change la valeur à donner au niveau de l'url c'est a dire au lieu de Type on donne t
    @RestResource(path = "byType")
    List<BankAccount> findByType(@Param("t") AccountType type);

}
