package com.guilhermemoreno.gestao_vagas.modules.candidate.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.guilhermemoreno.gestao_vagas.modules.candidate.CandidateEntity;
import com.guilhermemoreno.gestao_vagas.modules.candidate.CandidateRepository;
import com.guilhermemoreno.gestao_vagas.exceptions.UserAlreadyExists;
import jakarta.validation.Valid;
import com.guilhermemoreno.gestao_vagas.useCase.createCandidateUseCase;

@RestController
@RequestMapping("/candidate")
public class CandidateController {

    @Autowired
    private createCandidateUseCase createCandidateUseCase;


    @PostMapping("/")
    public ResponseEntity<CandidateEntity> create(@Valid @RequestBody CandidateEntity candidate) {
        try {
            return ResponseEntity.ok(this.createCandidateUseCase.execute(candidate));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(null);
        }
    }
}
