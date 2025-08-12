package io.github.andresleao.promocoesemail.step;

import io.github.andresleao.promocoesemail.domain.InteresseProdutoCliente;
import lombok.RequiredArgsConstructor;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@RequiredArgsConstructor
public class EnvioPromocaoClientesStepConfig {

    private final JobRepository jobRepository;
    private final PlatformTransactionManager platformTransactionManager;

    @Bean("envioPromocaoClientesStep")
    public Step envioPromocaoClientesStep(
        ItemReader<InteresseProdutoCliente> reader,
        ItemProcessor<InteresseProdutoCliente, SimpleMailMessage> processor,
        ItemWriter<SimpleMailMessage> writer
    ) {
        return new StepBuilder("envioPromocaoClientesStep", jobRepository)
                .<InteresseProdutoCliente, SimpleMailMessage>chunk(1, platformTransactionManager)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .build();
    }
}
