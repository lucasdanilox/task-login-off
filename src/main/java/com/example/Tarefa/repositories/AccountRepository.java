package com.example.Tarefa.repositories;

import com.example.Tarefa.entities.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountRepository extends JpaRepository<Account,Long> {


    @Query("SELECT " +
            "COALESCE(SUM(CASE WHEN a.accountType = 'ENTRADA' THEN a.amount ELSE 0 END), 0) - " +
            "COALESCE(SUM(CASE WHEN a.accountType = 'SAIDA' THEN a.amount ELSE 0 END), 0) " +
            "FROM Account a WHERE a.user.id = :userId")
    Double getBalanceByUserId(@Param("userId") Long userId);

}
