package org.example.service;

import org.example.domain.Employee;

import java.io.FileNotFoundException;
import java.io.IOException;

public interface IEmployeeService {

    /**
     * 保存
     * @param employee
     */
    void save(Employee employee);


    void dataInit() throws IOException;

    void truncateAll();

    void truncateTemp();
}
