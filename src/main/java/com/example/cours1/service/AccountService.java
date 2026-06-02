package com.example.cours1.service;

import com.example.cours1.dto.BankAccountRequestDTO;
import com.example.cours1.dto.BankAccountResponseDTO;
import com.example.cours1.entities.BankAccount;

public interface AccountService   {
    public BankAccountResponseDTO addAccount(BankAccountRequestDTO bankAccountDTO);
}
