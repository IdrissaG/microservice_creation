package com.example.cours1.service;

import com.example.cours1.dto.BankAccountRequestDTO;
import com.example.cours1.dto.BankAccountResponseDTO;
import com.example.cours1.entities.BankAccount;
import com.example.cours1.mappers.AccountMapper;
import com.example.cours1.repositories.BankAccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

@Service
@Transactional
public class AccountServiceImpl implements AccountService {
    @Autowired
    BankAccountRepository bankAccountRepository;
    @Autowired
    AccountMapper accountMapper;
    @Override
    public BankAccountResponseDTO addAccount(BankAccountRequestDTO bankAccountDTO) {
        BankAccount bankAccount = new BankAccount().builder()
                .type(bankAccountDTO.getType())
                .Currency(bankAccountDTO.getCurrency())
                .Balance(bankAccountDTO.getBalance())
                .createdAt(new Date())
                .build();

        com.example.cours1.entities.BankAccount saveBankAccount = bankAccountRepository.save(bankAccount);

        //mapping essentielement faire un transfere de donnée vers un dto
//        BankAccountResponseDTO bankAccountResponseDTO = new BankAccountResponseDTO().builder()
//                .id(saveBankAccount.getId())
//                .type(saveBankAccount.getType())
//                .Currency(saveBankAccount.getCurrency())
//                .Balance(saveBankAccount.getBalance())
//                .createdAt(new Date())
//                .build();
       return accountMapper.fromBankAccount(saveBankAccount);

    }
}
