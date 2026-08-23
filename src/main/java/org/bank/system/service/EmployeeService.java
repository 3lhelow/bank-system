package org.bank.system.service;

import org.bank.system.model.Employee;
import org.bank.system.security.PasswordEncryptionUtils;
import org.bank.system.security.Permission;
import org.bank.system.util.EmployeeMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.bank.system.config.ApplicationContext.*;

public class EmployeeService implements CRUD<Employee, String> {

    private static final String ADMIN_ID = "917e242f";

    @Override
    public Employee create(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null.");
        }

        if (employee.getId() == null || employee.getId().isBlank()) {
            throw new IllegalArgumentException("Employee ID cannot be null or blank.");
        }

        if (existsById(employee.getId())) {
            throw new IllegalArgumentException("Employee with Id '" + employee.getId() + "' already exists.");
        }

        encryptEmployeePassword(employee);

        FILE_HANDLING.writeToFile(EMPLOYEE_DATA, EmployeeMapper.toLine(employee));

        return employee;
    }

    private static void encryptEmployeePassword(Employee employee) {
        String employeePassword = employee.getPassword();
        String passwordEncrypted = PasswordEncryptionUtils.encryption(employeePassword);
        employee.setPassword(passwordEncrypted);
    }

    @Override
    public Optional<Employee> findById(String id) {
        if (id == null || id.isBlank()) {
            return Optional.empty();
        }

        List<String> employeeRecords = loadEmployeeRecords();

        for (String record : employeeRecords) {
            Employee employee = EmployeeMapper.toEmployee(record);

            if (employee.getId().equals(id)) {
                return Optional.of(employee);
            }
        }

        return Optional.empty();
    }

    public List<Employee> findAll() {
        List<String> employeeRecords = loadEmployeeRecords();
        List<Employee> employees = new ArrayList<>();

        for (String record : employeeRecords) {
            if (!record.isBlank()) {
                employees.add(EmployeeMapper.toEmployee(record));
            }
        }

        return employees;
    }

    @Override
    public boolean update(String id, Employee employee) {
        if (id == null || id.isBlank() || employee == null) {
            return false;
        }

        if (isAdmin(id)) {
            throw new IllegalStateException("The administrator account cannot be updated.");
        }

        List<String> employeeRecords = loadEmployeeRecords();
        int targetIndex = findEmployeeIndexById(employeeRecords, id);

        if (targetIndex == -1) {
            return false;
        }

        Employee updatedEmployee = prepareEmployeeWithPermissions(id, employee);

        encryptEmployeePassword(updatedEmployee);

        employeeRecords.set(targetIndex, EmployeeMapper.toLine(updatedEmployee));
        saveEmployeeRecords(employeeRecords);

        return true;
    }

    private Employee prepareEmployeeWithPermissions(String id, Employee employee) {
        int permissions = isAdmin(id) ? Permission.getAllPermissions() : employee.getPermissions();

        return new Employee(
                id,
                employee.getEmployeeName(),
                employee.getPassword(),
                permissions
        );
    }

    @Override
    public boolean deleteById(String id) {
        if (id == null || id.isBlank()) {
            return false;
        }

        if (isAdmin(id)) {
            throw new IllegalStateException("The administrator account cannot be deleted.");
        }

        List<String> employeeRecords = loadEmployeeRecords();
        int targetIndex = findEmployeeIndexById(employeeRecords, id);

        if (targetIndex == -1) {
            return false;
        }

        employeeRecords.remove(targetIndex);
        saveEmployeeRecords(employeeRecords);

        return true;
    }

    public boolean isAdmin(String id) {
        return ADMIN_ID.equals(id);
    }

    private boolean existsById(String id) {
        return findById(id).isPresent();
    }

    private int findEmployeeIndexById(List<String> employeeRecords, String id) {
        if (employeeRecords == null || employeeRecords.isEmpty()
                || id == null || id.isBlank()) {
            return -1;
        }

        int listSize = employeeRecords.size();

        for (int i = 0; i < listSize; i++) {
            Employee employee = EmployeeMapper.toEmployee(employeeRecords.get(i));

            if (employee.getId().equals(id)) {
                return i;
            }
        }

        return -1;
    }

    private List<String> loadEmployeeRecords() {
        return FILE_HANDLING.loadDataToList(EMPLOYEE_DATA);
    }

    private void saveEmployeeRecords(List<String> employeeRecords) {
        FILE_HANDLING.reWriteFile(EMPLOYEE_DATA, employeeRecords);
    }

}
