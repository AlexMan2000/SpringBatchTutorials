package org.example.tutorials._02_param_job.listeners;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 自定义作业状态监听器
 * 作业: 用于记录作业执行前，执行后的状态
 */
@Configuration
public class JobStatusListenerConfig {

    public static final String JOB_STATUS_LISTENER_NAME = "paramJobStatusListener";

    @Bean(JOB_STATUS_LISTENER_NAME)
    public JobStatusListener paramJobExecutionListener() {
        return new JobStatusListener();
    }

}
