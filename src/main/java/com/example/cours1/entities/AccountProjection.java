package com.example.cours1.entities;

import com.example.cours1.enums.AccountType;
import org.springframework.data.rest.core.config.Projection;

//ceci permet de selectionner donner specifique de notre entité en gros ce qu'on veux afficher dans notre json
@Projection(types = BankAccount.class, name = "p1")
public interface AccountProjection {
    public String getId();
    public AccountType getType();
    public Double getBalance();
}
