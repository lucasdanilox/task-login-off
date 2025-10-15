package com.example.Tarefa.repositories;

import com.example.Tarefa.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
