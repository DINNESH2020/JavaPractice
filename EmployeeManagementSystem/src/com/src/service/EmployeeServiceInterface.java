
package com.src.service;

import com.src.model.Employee;

public interface EmployeeServiceInterface {

    Employee[] employees = new Employee[10];

    int addEmployee(Employee e);

    int deleteEmployee(Employee e);

    int updateEmployee(Employee e);

    Employee display(int id);

    Employee[] display();

    int totalNoOfEmployees();
}
