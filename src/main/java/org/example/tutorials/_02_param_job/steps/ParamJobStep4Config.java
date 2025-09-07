package org.example.tutorials._02_param_job.steps;


import org.example.tutorials._02_param_job.tasklets.ParamJobStep4Tasklet;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ParamJobStep4Config {


    public static final String STEP_NAME = "paramJobStep4Name";

    @Autowired
    private StepBuilderFactory stepBuilderFactory;

    @Bean(STEP_NAME)
    public Step getParamJobStep3(
            ParamJobStep4Tasklet tasklet
    ) {
        return this.stepBuilderFactory
                .get(STEP_NAME)
                .tasklet(tasklet)
                .build();
    }
}
