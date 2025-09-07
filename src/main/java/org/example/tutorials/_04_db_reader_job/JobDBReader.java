package org.example.tutorials._04_db_reader_job;

import org.example.tutorials._04_db_reader_job.steps.DataReadStepConfig;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@EnableBatchProcessing
@SpringBootApplication
public class JobDBReader {

    public static final String JOB_DB_READER_NAME = "jobName1";

    @Autowired
    private JobBuilderFactory jobBuilderFactory;

    @Bean(JOB_DB_READER_NAME)
    public Job getJob(
        @Qualifier(DataReadStepConfig.DATA_READ_STEP_NAME) Step dataReadStep
    ) {
        return this.jobBuilderFactory
                .get(JOB_DB_READER_NAME)
                .incrementer(new RunIdIncrementer())
                .start(dataReadStep)
                .build();
    }

    public static void main(String[] args) {
        SpringApplication.run(JobDBReader.class);
    }
}
