package org.example.tutorials._02_param_job.tasklets;

import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.stereotype.Component;

import java.util.Map;

@StepScope
@Component
public class ParamJobStep1Tasklet implements Tasklet {

    @Override
    public RepeatStatus execute(StepContribution stepContribution, ChunkContext chunkContext) throws Exception {
        System.out.println("Param Job Step 1 executed");
        Map<String, Object> jobParameters = chunkContext.getStepContext().getJobParameters();
        System.out.println("params---name:"+jobParameters.get("name"));
        return RepeatStatus.FINISHED;
    }
}
