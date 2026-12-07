
package com.src.service;

import com.src.model.Employee;

public class EmployeeServiceImpl implements EmployeeServiceInterface {

    private final StringBuffer activityLog = new StringBuffer();

    @Override
    public int addEmployee(Employee e) {

        if (e == null) {
            return 0;
        }

        if (Employee.getTotalnoofemp() >= employees.length) {
            return 0;
        }

        if (display(e.getEmpid()) != null) {
            return 0;
        }

        employees[Employee.getTotalnoofemp()] = e;

        Employee.incTotalNoOfEmployees();

        activityLog.append("Added employee ID: ")
                .append(e.getEmpid()).append("\n");

        return 1;
    }

    @Override
    public int deleteEmployee(Employee e) {

        if (e == null) {
            return 0;
        }

        for (int i = 0; i < Employee.getTotalnoofemp(); i++) {

            if (employees[i].getEmpid() == e.getEmpid()) {

                for (int j = i; j < Employee.getTotalnoofemp() - 1; j++) {
                    employees[j] = employees[j + 1];
                }

                employees[Employee.getTotalnoofemp() - 1] = null;

                Employee.decTotalNoOfEmployees();

                activityLog.append("Deleted employee ID: ")
                        .append(e.getEmpid()).append("\n");

                return 1;
            }
        }

        return 0;
    }

    @Override
    public int updateEmployee(Employee e) {

        if (e == null) {
            return 0;
        }

        for (int i = 0; i < Employee.getTotalnoofemp(); i++) {

            if (employees[i].getEmpid() == e.getEmpid()) {

                employees[i] = e;

                activityLog.append("Updated employee ID: ")
                        .append(e.getEmpid()).append("\n");

                return 1;
            }
        }

        return 0;
    }

    @Override
    public Employee display(int id) {

        for (int i = 0; i < Employee.getTotalnoofemp(); i++) {

            if (employees[i].getEmpid() == id) {
                return employees[i];
            }
        }

        return null;
    }

    @Override
    public Employee[] display() {
        return employees;
    }

    @Override
    public int totalNoOfEmployees() {
        return Employee.getTotalnoofemp();
    }

    public String getActivityLog() {
        return activityLog.toString();
    }
}
