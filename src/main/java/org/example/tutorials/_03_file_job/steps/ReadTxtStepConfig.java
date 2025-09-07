package org.example.tutorials._03_file_job.steps;


import org.example.tutorials._03_file_job.items.TxtFileReaderConfig;
import org.example.tutorials._03_file_job.items.TxtFileWriterConfig;
import org.example.tutorials._03_file_job.model.User;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ReadTxtStepConfig {

    public static final String STEP_NAME = "ReadTxtStep";

    @Autowired
    private StepBuilderFactory stepBuilderFactory;

    @Bean(STEP_NAME)
    public Step getReadTxtStep(
          @Qualifier(TxtFileReaderConfig.TXT_FILE_READER_NAME) FlatFileItemReader<User> txtFileReader,
          @Qualifier(TxtFileWriterConfig.TXT_FILE_WRITER_NAME) ItemWriter<User> txtFileWriter
    ) {
        return this.stepBuilderFactory
                .get(STEP_NAME)
                // The first User is the type read from the ItemReader → input
                //The second User is the type passed to the ItemWriter → output
                .<User, User>chunk(3)
                .reader(txtFileReader)
                .writer(txtFileWriter)
                .build();
    }
}
