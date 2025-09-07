package org.example.tutorials._02_param_job.listeners;

import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.annotation.AfterJob;
import org.springframework.batch.core.annotation.BeforeJob;

public class JobStatusListener {

    @BeforeJob
    public void beforeJob(JobExecution jobExecution) {
        System.out.println("作业执行前");
        System.out.println(jobExecution.getStatus());
    }

    @AfterJob
    public void afterJob(JobExecution jobExecution) {
        System.out.println("作业执行后");
        System.out.println(jobExecution.getStatus());
    }

}
