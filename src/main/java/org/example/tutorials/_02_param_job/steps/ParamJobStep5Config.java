package org.example.tutorials._02_param_job.steps;


import org.example.tutorials._02_param_job.items.ParamJobStep5ItemProcessor;
import org.example.tutorials._02_param_job.items.ParamJobStep5ItemReader;
import org.example.tutorials._02_param_job.items.ParamJobStep5ItemWriter;
import org.example.tutorials._02_param_job.listeners.ParamJobStep5Listener;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ParamJobStep5Config {


    public static final String STEP_NAME = "paramJobStep5Name";

    public static final String STEP_READER_NAME = "paramJobStep5ReaderName";
    public static final String STEP_PROCESSOR_NAME = "paramJobStep5ProcessorName";
    public static final String STEP_WRITER_NAME = "paramJobStep5WriterName";

    public static final String STEP_LISTENER_NAME = "paramJobStep5ListenerName";
    @Autowired
    private StepBuilderFactory stepBuilderFactory;

    @Bean(STEP_READER_NAME)
    public ParamJobStep5ItemReader getReader() {
        return new ParamJobStep5ItemReader();
    }
    @Bean(STEP_WRITER_NAME)
    public ParamJobStep5ItemWriter getWriter() {
        return new ParamJobStep5ItemWriter();
    }
    @Bean(STEP_PROCESSOR_NAME)
    public ParamJobStep5ItemProcessor getProcessor() {
        return new ParamJobStep5ItemProcessor();
    }

    @Bean(STEP_LISTENER_NAME)
    public ParamJobStep5Listener getListener() { return new ParamJobStep5Listener();}


    @Bean(STEP_NAME)
    public Step getParamJobStep3(
            ParamJobStep5ItemReader reader,
            ParamJobStep5ItemProcessor processor,
            ParamJobStep5ItemWriter writer,
            ParamJobStep5Listener listener
            ) {
        return this.stepBuilderFactory
                .get(STEP_NAME)
                .listener(listener)
                .chunk(3)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .build();
    }
}
