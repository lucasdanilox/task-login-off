package com.example.Tarefa.dto;

import com.example.Tarefa.entities.Account;
import com.example.Tarefa.entities.AccountType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountDTO {

    private Long id;
    private String description;
    private BigDecimal amount;
    private AccountType accountType;
    private Long userid;



    public AccountDTO(Account entity){
        this.id = entity.getId();
        this.amount = entity.getAmount();
        this.description = entity.getDescription();
        this.accountType = entity.getAccountType();
        this.userid = entity.getId();
    }

}
