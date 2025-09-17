package com.project.Maven_Project.service;

import com.project.Maven_Project.dao.EmployeeDAO;
import com.project.Maven_Project.exception.EmployeeNotFoundException;
import com.project.Maven_Project.model.Employee;

import java.util.List;
import java.util.stream.Collectors;

public class EmployeeService {
    private EmployeeDAO dao = new EmployeeDAO();

    public void addEmployee(Employee emp) {
        dao.addEmployee(emp);
    }

    public List<Employee> getAllEmployees() {
        return dao.getAllEmployees();
    }

    public Employee getEmployeeById(int id) throws EmployeeNotFoundException {
        Employee emp = dao.getEmployeeById(id);
        if (emp == null) {
            throw new EmployeeNotFoundException("Employee ID " + id + " not found.");
        }
        return emp;
    }

    public void updateEmployee(Employee emp) throws EmployeeNotFoundException {
        try {
            dao.updateEmployee(emp);
        } catch (Exception e) {
            throw new EmployeeNotFoundException("Update failed, Employee not found.");
        }
    }

    public void deleteEmployee(int id) throws EmployeeNotFoundException {
        try {
            dao.deleteEmployee(id);
        } catch (Exception e) {
            throw new EmployeeNotFoundException("Delete failed, Employee not found.");
        }
    }


    public List<Employee> filterByDepartment(String dept) {
        return dao.getEmployeesByDepartment(dept);
    }

    public List<Employee> filterBySalaryRange(double min, double max) {
        return dao.getEmployeesBySalaryRange(min, max);
    }

    public List<Object[]> countEmployeesByDepartment() {
        return dao.countEmployeesPerDepartment();
    }

    public List<Employee> sortEmployees(String sortBy) {
        return dao.getEmployeesSorted(sortBy);
    }
}

