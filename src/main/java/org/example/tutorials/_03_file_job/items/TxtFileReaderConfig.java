package org.example.tutorials._03_file_job.items;

import org.example.tutorials._03_file_job.mappers.UserItemReaderMapper;
import org.example.tutorials._03_file_job.model.User;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;

@Configuration
public class TxtFileReaderConfig {

    public static final String TXT_FILE_READER_NAME = "txtFlatFileReaderName";

    public static final String TXT_FILE_MAPPER_NAME = "txtFlatFileMapperName";

    public static final String DELIMITER = "#";

    private static final String[] COLUMNE_NAMES = {"id", "name", "age", "province","city","area"};


    @Bean(TXT_FILE_MAPPER_NAME)
    public UserItemReaderMapper getUserMapper() {
        return new UserItemReaderMapper();
    }

    @Bean(TXT_FILE_READER_NAME)
    public FlatFileItemReader<User> getItemReader(
            @Qualifier(TXT_FILE_MAPPER_NAME) UserItemReaderMapper mapper
    ) {
        return new FlatFileItemReaderBuilder<User>()
                .name(TXT_FILE_READER_NAME)
                // 文件读取
                .resource(new ClassPathResource("user2.txt"))
                // 解析数据
                .delimited().delimiter(DELIMITER)
                // 列名
                .names(COLUMNE_NAMES)
                // 封装数据
                .fieldSetMapper(mapper)
                .build();
    }
}
