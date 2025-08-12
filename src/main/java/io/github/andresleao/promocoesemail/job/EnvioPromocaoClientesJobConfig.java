package io.github.andresleao.promocoesemail.job;

import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableBatchProcessing
@RequiredArgsConstructor
public class EnvioPromocaoClientesJobConfig {

    private final JobRepository jobRepository;

    @Bean("envioPromocaoClientesJob")
    public Job envioPromocaoClientesJob(Step envioPromocaoClientesStep) {
        return new JobBuilder("envioPromocaoClientesJob", jobRepository)
                .start(envioPromocaoClientesStep)
                .incrementer(new RunIdIncrementer())
                .build();
    }
}
