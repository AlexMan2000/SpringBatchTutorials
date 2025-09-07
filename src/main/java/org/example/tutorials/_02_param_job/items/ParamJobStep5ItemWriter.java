package org.example.tutorials._02_param_job.items;

import org.springframework.batch.item.ItemWriter;


import java.util.List;


public class ParamJobStep5ItemWriter implements ItemWriter<String> {

    @Override
    public void write(List<? extends String> list) throws Exception {
        System.out.println("--------writer------");

    }
}
