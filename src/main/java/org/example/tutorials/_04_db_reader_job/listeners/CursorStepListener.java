package org.example.tutorials._04_db_reader_job.listeners;

import org.springframework.batch.core.ExitStatus;
import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.StepExecutionListener;

public class CursorStepListener implements StepExecutionListener {

    @Override
    public void beforeStep(StepExecution stepExecution) {
        System.out.println("步骤1执行前");
    }

    @Override
    public ExitStatus afterStep(StepExecution stepExecution) {
        System.out.println("步骤1执行后");
        return ExitStatus.COMPLETED;
    }
}
