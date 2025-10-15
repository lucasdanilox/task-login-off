package com.example.Tarefa.controllers;


import com.example.Tarefa.dto.AccountDTO;
import com.example.Tarefa.services.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping(value = "/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @PostMapping
    public ResponseEntity<AccountDTO> insert(@RequestBody AccountDTO dto){
        dto = accountService.insert(dto);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(dto.getId()).toUri();
        return ResponseEntity.created(uri).body(dto);
    }

    @GetMapping(value = "/balance/{userId}")
    public ResponseEntity<Double> getBalanceByUser(@PathVariable Long userId){
        Double balance = accountService.getBalanceByUser(userId);
        return ResponseEntity.ok(balance);
    }

}
