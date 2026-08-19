package com.guilhermemoreno.gestao_vagas.modules.candidate.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.guilhermemoreno.gestao_vagas.modules.candidate.CandidateEntity;
import com.guilhermemoreno.gestao_vagas.modules.candidate.CandidateRepository;
import com.guilhermemoreno.gestao_vagas.exceptions.UserAlreadyExists;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/candidate")
public class CandidateController {

    @Autowired
    private CandidateRepository candidateRepository;


    @PostMapping("/")
    public CandidateEntity create(@Valid @RequestBody CandidateEntity candidate) { 

        this.candidateRepository.findByUsernameOrEmail(candidate.getUsername(), candidate.getEmail())
            .ifPresent(c -> {
                throw new UserAlreadyExists("Usuário ou email já cadastrado");
            });
        return this.candidateRepository.save(candidate);
    }
}
