package org.bank.system.service;

import org.bank.system.model.Employee;
import org.bank.system.util.EmployeeMapper;

import java.util.List;
import java.util.Optional;

import static org.bank.system.config.ApplicationContext.*;

public class EmployeeService {

    public Optional<Employee> findEmployee(String id) {
        if (id == null || id.isBlank()) {
            return Optional.empty();
        }

        List<String> loadDataToList = FILE_HANDLING.loadDataToList(EMPLOYEE_DATA);

        for (String line : loadDataToList) {
            Employee employee = EmployeeMapper.toEmployee(line);

            if (employee.getId().equals(id)) {
                return Optional.of(employee);
            }
        }

        return Optional.empty();
    }



}
