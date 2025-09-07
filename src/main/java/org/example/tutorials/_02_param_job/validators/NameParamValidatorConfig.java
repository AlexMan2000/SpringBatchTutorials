package org.example.tutorials._02_param_job.validators;

import org.springframework.batch.core.JobParametersInvalidException;
import org.springframework.batch.core.JobParametersValidator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.util.StringUtils;

@Configuration
public class NameParamValidatorConfig {

    public static final String PARAM_NAME_VALIDATOR_NAME = "paramJobNameValidator";

    @Bean(PARAM_NAME_VALIDATOR_NAME)
    public JobParametersValidator paramJobNameValidator() {
        return jobParameters -> {
            String name = jobParameters.getString("name");

            if (!StringUtils.hasText(name)) {
                throw new JobParametersInvalidException("name 参数不能为空");
            }
        };
    }
}
