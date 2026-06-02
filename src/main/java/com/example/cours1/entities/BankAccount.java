package com.example.cours1.entities;

import com.example.cours1.enums.AccountType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder // pour povoir faire objet.builder.name('le nom').build(); pour creer un objet
public class BankAccount {
    @Id
    @GeneratedValue
    private String id;
    private Date createdAt;
    private String Currency;
    private Double Balance;
    @Enumerated(EnumType.STRING)
    private AccountType type;
}
