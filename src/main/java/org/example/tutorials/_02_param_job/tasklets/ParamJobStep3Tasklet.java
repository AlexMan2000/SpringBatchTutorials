package org.example.tutorials._02_param_job.tasklets;


import org.springframework.batch.core.StepContribution;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.core.scope.context.ChunkContext;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.item.ExecutionContext;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.stereotype.Component;

import java.util.Map;

@StepScope
@Component
public class ParamJobStep3Tasklet implements Tasklet {


    @Override
    public RepeatStatus execute(StepContribution stepContribution, ChunkContext chunkContext) throws Exception {
        // Get the Step execution context

        // 可以获取共享数据，但是不允许修改(不推荐使用)
//        Map<String, Object> stepExecutionContext = chunkContext.getStepContext().getStepExecutionContext();
        // 通过执行上个下文对象获取和设置参数(推荐使用)

        // 1. 通过StepExecutionContext中设置的数据，在Step3中设置的数据，Step4中拿不到，数据不共享
        ExecutionContext stepEC = chunkContext.getStepContext().getStepExecution().getExecutionContext();
        stepEC.put("key-step3-step", "value-step3-step");

        // 2. 通过JobExecutionContext中设置的数据, 在Step3中设置的参数，Step4中拿得到，数据共享
        ExecutionContext jobEC = chunkContext.getStepContext().getStepExecution().getJobExecution().getExecutionContext();
        jobEC.put("key-step3-job", "value-step3-job");

        return RepeatStatus.FINISHED;
    }
}
