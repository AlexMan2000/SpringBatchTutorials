package org.example.mapper;

import org.example.domain.Employee;

public interface EmployeeMapper {

    /**
     * 保存
     * @param employee
     * @return
     */
    int save(Employee employee);

    int saveTemp(Employee employee);

    void truncateAll();

    void truncateTemp();


}
