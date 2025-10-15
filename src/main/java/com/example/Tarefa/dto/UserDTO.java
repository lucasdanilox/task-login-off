package com.example.Tarefa.dto;


import com.example.Tarefa.entities.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {

    private Long id;
    private String email;
    private String password;

    public UserDTO(User entity){
        this.email = entity.getEmail();
        this.password = entity.getPassword();
        this.id = entity.getId();
    }
}
