package org.example.tutorials._02_param_job.listeners;

import org.springframework.batch.core.ExitStatus;
import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.StepExecutionListener;

public class ParamJobStep5Listener implements StepExecutionListener {


    @Override
    public void beforeStep(StepExecution stepExecution) {
        System.out.println("步骤五执行之前");
    }

    @Override
    public ExitStatus afterStep(StepExecution stepExecution) {
        System.out.println("步骤五执行之后");
        return stepExecution.getExitStatus();
    }
}
