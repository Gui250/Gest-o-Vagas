package com.guilhermemoreno.gestao_vagas.modules.company;

import java.util.UUID;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.validator.constraints.Length;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.NotBlank;



@Entity(name = "company")
@Data
public class CompanyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String username; 

    @Email(message = "O email deve ser válido")
    private String email; 
    @Length(min = 8, max = 12, message = "A senha deve ter entre 8 e 12 caracteres")
    @Pattern(regexp = "^[a-zA-Z0-9]+$", message = "O username deve conter apenas letras e números")
    @NotBlank(message = "A senha é obrigatória")
    private String password;
    private String website;
    @CreationTimestamp
    private LocalDateTime createdAt;
    

}
