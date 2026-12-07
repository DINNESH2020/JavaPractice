
package com.src.model;

public class TemporaryEmployee extends Employee {

    private final String employmentType = "Temporary";

    public TemporaryEmployee() {
        super();
    }

    public TemporaryEmployee(int empid, String empname,
            String mobileno, String emailid,
            int productivityscore, int teamscore,
            double basicSalary) {

        super(empid, empname, mobileno, emailid,
                productivityscore, teamscore, basicSalary);

        recalculatePerformance();
    }

    @Override
    public String getEmploymentType() {
        return employmentType;
    }

    @Override
    public void calcSalary() {
        setSalaryDetails(0, getBasicSalary());
    }

    @Override
    public void display() {
        System.out.println("\nTemporary Employee Details");
        super.display();
    }
}
