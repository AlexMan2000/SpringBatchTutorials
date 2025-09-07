package org.example.tutorials._02_param_job.tasklets;

import org.example.tutorials._02_param_job.steps.ParamJobStep2Config;
import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@StepScope
@Component
public class ParamJobStep2Tasklet implements Tasklet {

    @Value("#{jobParameters['" + ParamJobStep2Config.PARAM_NAME_KEY + "']}")
    private String userName;

    @Value("#{jobParameters['" + ParamJobStep2Config.PARAM_DATE_KEY + "']}")
    private String currentDateTime;


    @Override
    public RepeatStatus execute(StepContribution stepContribution, ChunkContext chunkContext) throws Exception {

        System.out.println("获取任务执行状态" + stepContribution.getStepExecution().getStatus());
        System.out.println("Parameter from user side:" + userName);
        System.out.println("Daily Incrementer: " + currentDateTime);
        return RepeatStatus.FINISHED;
    }
}
