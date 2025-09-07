package org.example.tutorials._03_file_job;


import org.example.tutorials._03_file_job.steps.ReadTxtStepConfig;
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
public class JobFile {

    private static final String JOB_NAME = "job_name2";

    @Autowired
    private JobBuilderFactory jobBuilderFactory;

    @Bean(JOB_NAME)
    public Job getFileReadJob(
            @Qualifier(ReadTxtStepConfig.STEP_NAME) Step txtFileReadStep
    ) {
        return this.jobBuilderFactory
                .get(JOB_NAME)
                .incrementer(new RunIdIncrementer())
                .start(txtFileReadStep)
                .build();
    }

    public static void main(String[] args) {
        SpringApplication.run(JobFile.class, args);
    }

}
