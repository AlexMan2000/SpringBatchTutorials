package org.example.tutorials._04_db_reader_job.steps;


import org.example.tutorials._04_db_reader_job.items.CursorDBReaderConfig;
import org.example.tutorials._04_db_reader_job.items.CursorDBWriterConfig;
import org.example.tutorials._04_db_reader_job.listeners.CursorChunkListener;
import org.example.tutorials._04_db_reader_job.listeners.CursorStepListener;
import org.example.tutorials._04_db_reader_job.models.User;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.database.JdbcCursorItemReader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataReadStepConfig {

    public static final String DATA_READ_STEP_NAME = "step_name_db";
    public static final String DATA_READ_CHUNK_LISTENER_NAME = "step_chunk_listener_db";

    public static final String DATA_READ_STEP_LISTENER_NAME = "step_listener_db";


    @Autowired
    private StepBuilderFactory stepBuilderFactory;

    @Bean(DATA_READ_CHUNK_LISTENER_NAME)
    public CursorChunkListener getChunkListener() {
        return new CursorChunkListener();
    }

    @Bean(DATA_READ_STEP_LISTENER_NAME)
    public CursorStepListener getStepListener() {
        return new CursorStepListener();
    }


    @Bean(DATA_READ_STEP_NAME)
    public Step getStep(
            @Qualifier(CursorDBReaderConfig.CURSOR_DB_READER_NAME)JdbcCursorItemReader<User> reader,
            @Qualifier(CursorDBWriterConfig.CURSOR_DB_WRITER_NAME) ItemWriter<User> writer
            ) {
        return this.stepBuilderFactory
                .get(DATA_READ_STEP_NAME)
                .listener(getChunkListener())
                .listener(getStepListener())
                .<User,User>chunk(3)
                .reader(reader)
                .writer(writer)
                .build();
    }
}
