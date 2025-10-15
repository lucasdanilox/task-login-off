package com.example.Tarefa.services;

import com.example.Tarefa.dto.AccountDTO;
import com.example.Tarefa.entities.Account;
import com.example.Tarefa.entities.User;
import com.example.Tarefa.repositories.AccountRepository;
import com.example.Tarefa.repositories.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;
    @Autowired
    private UserRepository userRepository;


    public Double getBalanceByUser(Long userId){
        return accountRepository.getBalanceByUserId(userId);
    }

    @Transactional
    public AccountDTO insert(AccountDTO dto){

        Account entity = new Account();
        copyDtoToEntity(dto, entity);
        entity = accountRepository.save(entity);

        return new AccountDTO(entity);


    }


    private void copyDtoToEntity (AccountDTO dto, Account entity){

        User user = userRepository.findById(dto.getUserid())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        entity.setAmount(dto.getAmount());
        entity.setDescription(dto.getDescription());
        entity.setAccountType(dto.getAccountType());
        entity.setId(dto.getId());
        entity.setUser(user);

    }


}
