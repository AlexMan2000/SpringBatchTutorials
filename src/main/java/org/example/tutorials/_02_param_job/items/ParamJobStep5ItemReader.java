package org.example.tutorials._02_param_job.items;

import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.NonTransientResourceException;
import org.springframework.batch.item.ParseException;
import org.springframework.batch.item.UnexpectedInputException;

public class ParamJobStep5ItemReader implements ItemReader<java.lang.String> {

    private int readCount = 10;

    @Override
    public java.lang.String read() throws Exception, UnexpectedInputException, ParseException, NonTransientResourceException {
        if (readCount <= 0) {
            return null;
        } else {
            System.out.println("-----------read---------");
            readCount--;
            return java.lang.String.format("Remaining read count: %d", readCount);
        }
    }
}
