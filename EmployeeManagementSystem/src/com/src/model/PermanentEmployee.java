
package com.src.model;

public class PermanentEmployee extends Employee {

    private final String employmentType = "Permanent";

    public PermanentEmployee() {
        super();
    }

    public PermanentEmployee(int empid, String empname,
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

        double bonus = calculateBonusPercentage();

        double monthlySalary = getBasicSalary()
                + (getBasicSalary() * bonus / 100);

        setSalaryDetails(bonus, monthlySalary);
    }

    @Override
    public void display() {
        System.out.println("\nPermanent Employee Details");
        super.display();
    }
}
