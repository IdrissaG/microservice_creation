package com.example.cours1.dto;

import com.example.cours1.enums.AccountType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BankAccountRequestDTO {
    private String id;
    private Date createdAt;
    private String Currency;
    private Double Balance;
    private AccountType type;

}

