package org.example.tutorials._03_file_job.items;

import org.example.tutorials._03_file_job.model.User;
import org.springframework.batch.item.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TxtFileWriterConfig {


    public static final String TXT_FILE_WRITER_NAME = "txtFileWriterName";

    @Bean(TXT_FILE_WRITER_NAME)
    public ItemWriter<User> getItemWriter() {
        return items -> items.forEach(System.out::println);
    }


}
