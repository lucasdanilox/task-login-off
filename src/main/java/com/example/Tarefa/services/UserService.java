package com.example.Tarefa.services;


import com.example.Tarefa.dto.UserDTO;
import com.example.Tarefa.entities.User;

import com.example.Tarefa.repositories.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;


    @Transactional
    public UserDTO insert(UserDTO dto){

        User entity = new User();
        copyDtoToEntity(dto, entity);
        entity = userRepository.save(entity);

        return new UserDTO(entity);


    }

    private void copyDtoToEntity(UserDTO dto, User entity ){

        entity.setEmail(dto.getEmail());
        entity.setPassword(dto.getPassword());

    }
}
