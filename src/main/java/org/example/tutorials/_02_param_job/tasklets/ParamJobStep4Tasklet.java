package org.example.tutorials._02_param_job.tasklets;


import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.item.ExecutionContext;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.stereotype.Component;

@StepScope
@Component
public class ParamJobStep4Tasklet implements Tasklet {


    @Override
    public RepeatStatus execute(StepContribution stepContribution, ChunkContext chunkContext) throws Exception {
        // Get the Step execution context
        // 1. 通过StepExecutionContext中设置的数据，在Step3中设置的数据，Step4中拿不到，数据不共享
        ExecutionContext stepEC = chunkContext.getStepContext().getStepExecution().getExecutionContext();
        System.err.println(stepEC.get("key-step3-step"));

        // 2. 通过JobExecutionContext中设置的数据, 在Step3中设置的参数，Step4中拿得到，数据共享
        ExecutionContext jobEC = chunkContext.getStepContext().getStepExecution().getJobExecution().getExecutionContext();
        System.err.println(jobEC.get("key-step3-job"));

        return RepeatStatus.FINISHED;
    }
}
