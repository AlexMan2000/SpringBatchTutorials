package org.example.tutorials._02_param_job.steps;


import org.example.tutorials._02_param_job.tasklets.ParamJobStep3Tasklet;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ParamJobStep3Config {


    public static final String STEP_NAME = "paramJobStep3Name";

    @Autowired
    private StepBuilderFactory stepBuilderFactory;

    @Bean(STEP_NAME)
    public Step getParamJobStep3(
            ParamJobStep3Tasklet tasklet
    ) {
        return this.stepBuilderFactory
                .get(STEP_NAME)
                .tasklet(tasklet)
                .build();
    }
}
