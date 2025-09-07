package org.example.tutorials._04_db_reader_job.items;

import org.example.tutorials._04_db_reader_job.mappers.UserRowMapper;
import org.example.tutorials._04_db_reader_job.models.User;
import org.springframework.batch.item.database.JdbcCursorItemReader;
import org.springframework.batch.item.database.builder.JdbcCursorItemReaderBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class CursorDBReaderConfig {

    public static final String CURSOR_DB_READER_NAME = "reader_name";
    public static final String DATA_ROW_MAPPER_NAME = "step_row_mapper_name_db";

    @Autowired
    private DataSource dataSource;

    @Bean(DATA_ROW_MAPPER_NAME)
    public UserRowMapper getRowMapper() {
        return new UserRowMapper();
    }

    @Bean(CURSOR_DB_READER_NAME)
    public JdbcCursorItemReader<User> getCursorReader(
            @Qualifier(DATA_ROW_MAPPER_NAME) UserRowMapper mapper

    ) {
        return new JdbcCursorItemReaderBuilder<User>()
                .name(CURSOR_DB_READER_NAME)
                // 连接数据库， spring容器自己实现
                .dataSource(dataSource)
                // 执行sql查询逻辑
                .sql("select * from user")
                // 用于指定占位符应该是什么值
//                .preparedStatementSetter(new ArgumentPreparedStatementSetter(new Object[]{16}))
                // 数据库中读出的数据和用户User对象属性一一映射
                .rowMapper(mapper)
                .build();
    }
}
