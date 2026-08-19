package com.guilhermemoreno.gestao_vagas.useCase;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.guilhermemoreno.gestao_vagas.modules.company.CompanyEntity;
import com.guilhermemoreno.gestao_vagas.modules.company.CompanyRepository;

@Service
public class createCompanyUseCase {

    @Autowired
    private CompanyRepository companyRepository;

    public CompanyEntity execute(CompanyEntity companyEntity) {
        return this.companyRepository.save(companyEntity);
    }
}
