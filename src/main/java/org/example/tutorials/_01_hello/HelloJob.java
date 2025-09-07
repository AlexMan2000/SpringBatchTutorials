package org.example.tutorials._01_hello;


import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.batch.repeat.RepeatStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@EnableBatchProcessing
@SpringBootApplication
public class HelloJob {

    @Autowired  // Spring会在启动时自动创建一个JobLauncher的Bean
    private JobLauncher jobLauncher;

    @Autowired
    private JobBuilderFactory jobBuilderFactory;

    @Autowired
    private StepBuilderFactory stepBuilderFactory;

    @Bean
    public Tasklet tasklet1() {
        return (stepContribution, chunkContext) -> {
            System.out.println("任务1你好，执行好了");
            return RepeatStatus.FINISHED;
        };
    }

    @Bean
    public Tasklet tasklet2() {
        return (stepContribution, chunkContext) -> {
            System.out.println("任务2你好，执行好了");
            return RepeatStatus.FINISHED;
        };
    }

    // @Bean(beanName), 后续在遇到相同类名对应多个类的实例的时候可以通过@Autowired @Qualifer(beanName)来指定导入
    @Bean("Step1")
    public Step step1() {
        return stepBuilderFactory.get("step1").tasklet(tasklet1()).build();
    }

    @Bean("Step2")
    public Step step2() {
        return stepBuilderFactory.get("Step2").tasklet(tasklet2()).build();
    }

    @Bean("JobEntry")
    public Job mainJob() {
        return jobBuilderFactory.get("JobEntry").start(step1()).next(step2()).build();
    }

    public static void main(String[] args) {
        SpringApplication.run(HelloJob.class, args);
    }
}