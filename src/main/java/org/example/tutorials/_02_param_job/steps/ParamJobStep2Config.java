package org.example.tutorials._02_param_job.steps;


import org.example.tutorials._02_param_job.tasklets.ParamJobStep2Tasklet;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ParamJobStep2Config {

    public static final String STEP_NAME = "ParmJobStep2";

    public static final String PARAM_NAME_KEY = "name";

    public static final String PARAM_DATE_KEY = "daily";

    @Autowired
    private StepBuilderFactory stepBuilderFactory;



    @Bean(STEP_NAME)
    public Step paramJobStep2(
            ParamJobStep2Tasklet paramJobStep2Tasklet
    ) {
        return stepBuilderFactory
                .get(STEP_NAME)
                .tasklet(paramJobStep2Tasklet)
                .build();
    }
}
