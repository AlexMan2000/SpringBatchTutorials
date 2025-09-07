package org.example.tutorials._02_param_job.steps;


import org.example.tutorials._02_param_job.tasklets.ParamJobStep1Tasklet;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ParamJobStep1Config {

    public static final String STEP_NAME = "ParmJobStep1";

    @Autowired
    private StepBuilderFactory stepBuilderFactory;

    @Bean(STEP_NAME)
    public Step paramJobStep1(
            ParamJobStep1Tasklet paramJobStep1Tasklet
    ) {
        return stepBuilderFactory.get(STEP_NAME).tasklet(paramJobStep1Tasklet).build();
    }
}
