package com.example.cours1;

import com.example.cours1.entities.BankAccount;
import com.example.cours1.enums.AccountType;
import com.example.cours1.repositories.BankAccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.UUID;

@SpringBootApplication
public class Cours1Application {

    public static void main(String[] args) {
        SpringApplication.run(Cours1Application.class, args);
    }

    //bean fait que cette fonction s'execute au demarrage
    @Bean
    CommandLineRunner start(BankAccountRepository bankaccountrepository)
    {
      return args -> {
          //creation de comptes à injecter dans la base de donnée
          for (int i = 0; i < 10; i++) {
              BankAccount bankAccount = BankAccount.builder()
    //                      .id(UUID.randomUUID().toString())
                      .type(Math.random()>0.5? AccountType.CURRENT_ACCOUNT: AccountType.SAVING_ACCOUNT)
                      .Balance(Math.random()*90000)
                      .createdAt(new Date())
                      .Currency("MAD")
                      .build();
              bankaccountrepository.save(bankAccount);

          }
      };
    }

}
