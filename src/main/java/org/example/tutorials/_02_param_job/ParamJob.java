package org.example.tutorials._02_param_job;


import org.example.tutorials._02_param_job.incrementers.DailyTimestampParamIncrementer;
import org.example.tutorials._02_param_job.listeners.JobStatusListener;
import org.example.tutorials._02_param_job.listeners.JobStatusListenerConfig;
import org.example.tutorials._02_param_job.steps.*;
import org.example.tutorials._02_param_job.validators.NameParamValidatorConfig;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParametersValidator;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@EnableBatchProcessing
@SpringBootApplication
public class ParamJob {

    public static final String JOB_NAME = "ParmaJob5";

    @Autowired
    private JobBuilderFactory jobBuilderFactory;

    @Bean(JOB_NAME)
    public Job mainJob(
            @Qualifier(ParamJobStep1Config.STEP_NAME) Step paramJobStep1,
            @Qualifier(ParamJobStep2Config.STEP_NAME) Step paramJobStep2,
            @Qualifier(ParamJobStep3Config.STEP_NAME) Step paramJobStep3,
            @Qualifier(ParamJobStep4Config.STEP_NAME) Step paramJobStep4,
            @Qualifier(ParamJobStep5Config.STEP_NAME) Step paramJobStep5,
            @Qualifier(NameParamValidatorConfig.PARAM_NAME_VALIDATOR_NAME) JobParametersValidator nameParamValidator,
            @Qualifier(JobStatusListenerConfig.JOB_STATUS_LISTENER_NAME) JobStatusListener jobExecutionListener
            ) {
        return jobBuilderFactory
                .get(JOB_NAME)
                .incrementer(new DailyTimestampParamIncrementer())
                .listener(jobExecutionListener)
                .start(paramJobStep1)
                .validator(nameParamValidator)
                .next(paramJobStep2)
                .next(paramJobStep3)
                .next(paramJobStep4)
                .next(paramJobStep5)
                .build();
    }

    public static void main(String[] args) {
        SpringApplication.run(ParamJob.class, args);
    }
}