package com.guilhermemoreno.gestao_vagas.modules.candidate;

import java.util.UUID;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import org.hibernate.validator.constraints.Length;
// Lombok para gerar os getters, setters, toString, equals e hashCode
@Data
public class CandidateEntity {

    private UUID id;

    private String name; 
    @Pattern(regexp = "^[a-zA-Z0-9]+$", message = "O username deve conter apenas letras e números")
    private String username;

    @Email(message = "O email deve ser válido") 
    private String email; 
    
    @Length(min = 8, max = 12, message = "A senha deve ter entre 8 e 12 caracteres")
    private String password; 
    private String curriculum; 

}
