package org.example.tutorials._03_file_job.mappers;

import org.example.tutorials._03_file_job.model.User;
import org.springframework.batch.item.file.mapping.FieldSetMapper;
import org.springframework.batch.item.file.transform.FieldSet;
import org.springframework.validation.BindException;

public class UserItemReaderMapper implements FieldSetMapper<User> {

    @Override
    public User mapFieldSet(FieldSet fieldSet) throws BindException {
        User user = new User();


        long id = fieldSet.readLong("id");
        String name = fieldSet.readString("name");
        int age = fieldSet.readInt("age");
        String province = fieldSet.readString("province");
        String city = fieldSet.readString("city");
        String area = fieldSet.readString("area");
        String address = "" + province + city + area;

        user.setId(id);
        user.setName(name);
        user.setAge(age);
        user.setAddress(address);
        return user;

    }
}
