package com.guilhermemoreno.gestao_vagas.modules.job;

import org.springframework.stereotype.Service;

@Service
public class CreateJobUseCase {
    private JobRepository jobRepository;

    public JobEntity execute(JobEntity jobEntity) {
        return this.jobRepository.save(jobEntity);
    }
}
