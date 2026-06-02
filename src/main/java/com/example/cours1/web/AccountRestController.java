package com.example.cours1.web;

import com.example.cours1.dto.BankAccountRequestDTO;
import com.example.cours1.dto.BankAccountResponseDTO;
import com.example.cours1.entities.BankAccount;
import com.example.cours1.repositories.BankAccountRepository;
import com.example.cours1.service.AccountService;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api")
public class AccountRestController {

    private BankAccountRepository bankAccountRepository;
    private AccountService accountService;


    public AccountRestController(BankAccountRepository bankAccountRepository, AccountService accountService) {
        this.bankAccountRepository = bankAccountRepository;
        this.accountService = accountService;
    }

    //on mets le nom de l'entité
    @GetMapping("/bankAcounts")
    public List<BankAccount>bankAccounts(){
        return bankAccountRepository.findAll();
    }

    @GetMapping("/bankAcounts/{id}")
    //@pathvariable pour indiquer que c'est un parametre qui va etre recuperer en fonction du path
    public BankAccount bankAccounts(@PathVariable String id){
        return bankAccountRepository.findById(id).orElseThrow(()->new RuntimeException(String.format("Account %s not found",id)));
    }

    @PostMapping("/bankAccounts/add")
    //@requestbody pour prendre les informations dans le corps de la requete
    public BankAccountResponseDTO addBankAccount(@RequestBody BankAccountRequestDTO requestDTO){
        if (requestDTO!=null){
            return accountService.addAccount(requestDTO);
        }
        return null;
    }


    @PutMapping("/bankAccounts/update/{id}")
    public BankAccount updateBankAccount(@PathVariable String id, @RequestBody BankAccount bankAccount){
         BankAccount bankAccount1 = bankAccountRepository.findById(id).orElseThrow(()->new RuntimeException(String.format("Account %s not found",id)));
         if(bankAccount.getBalance()!=null)bankAccount1.setBalance(bankAccount.getBalance());
         if(bankAccount.getCurrency()!=null)bankAccount1.setCurrency(bankAccount.getCurrency());
         if(bankAccount.getType()!=null) bankAccount1.setType(bankAccount.getType());
         bankAccount1.setCreatedAt(new Date());
       return   bankAccountRepository.save(bankAccount1);
    }

    @DeleteMapping("/bankAccounts/delete/{id}")
    public void deleteBankAccount(@PathVariable String id){
        bankAccountRepository.deleteById(id);
    }
}
