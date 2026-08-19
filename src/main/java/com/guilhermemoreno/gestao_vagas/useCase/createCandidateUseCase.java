package com.guilhermemoreno.gestao_vagas.useCase;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.guilhermemoreno.gestao_vagas.modules.candidate.CandidateEntity;
import com.guilhermemoreno.gestao_vagas.modules.candidate.CandidateRepository;

@Service
public class createCandidateUseCase {
    @Autowired
    private CandidateRepository candidateRepository;

    public CandidateEntity execute(CandidateEntity candidate) {
        Optional<CandidateEntity> candidateOptional = candidateRepository.findByUsernameOrEmail(candidate.getUsername(), candidate.getEmail());
        if (candidateOptional.isPresent()) {
            throw new RuntimeException("Candidate already exists");
        }
        return candidateRepository.save(candidate);
    }
}
