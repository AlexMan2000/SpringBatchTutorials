package org.example.tutorials._02_param_job.items;

import org.springframework.batch.item.ItemProcessor;

public class ParamJobStep5ItemProcessor<String> implements ItemProcessor<String, java.lang.String> {

    @Override
    public java.lang.String process(String s) throws Exception {
        return "-----process-ret----" + s;
    }
}
