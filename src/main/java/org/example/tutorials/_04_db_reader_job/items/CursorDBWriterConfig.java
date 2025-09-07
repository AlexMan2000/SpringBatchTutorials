package org.example.tutorials._04_db_reader_job.items;


import org.example.tutorials._04_db_reader_job.models.User;
import org.springframework.batch.item.ItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CursorDBWriterConfig {


    public static final String CURSOR_DB_WRITER_NAME = "writer_name";


    @Bean(CURSOR_DB_WRITER_NAME)
    public ItemWriter<User> getWriter() {
        return items -> items.forEach(System.out::println);
    }
}
