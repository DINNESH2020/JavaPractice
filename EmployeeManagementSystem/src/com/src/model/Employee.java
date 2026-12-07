
package com.src.model;

import com.src.util.EmployeeValidator;

public abstract class Employee implements Cloneable {

    private int empid;
    private String empname;
    private String mobileno;
    private String emailid;
    private int productivityscore;
    private int teamscore;
    private int totalperfscore;
    private double percentage;
    private char grade;
    private double basicSalary;
    private double bonusPercentage;
    private double monthlySalary;
    private double annualSalary;

    public static final int TOTAL_PERF_MARKS = 200;
    private static int totalnoofemp = 0;

    public Employee() {
    }

    public Employee(int empid, String empname, String mobileno,
            String emailid, int productivityscore,
            int teamscore, double basicSalary) {

        setEmpid(empid);
        setEmpname(empname);
        setMobileno(mobileno);
        setEmailid(emailid);
        setProductivityscore(productivityscore);
        setTeamscore(teamscore);
        setBasicSalary(basicSalary);
    }

    public int getEmpid() {
        return empid;
    }

    public void setEmpid(int empid) {
        if (empid <= 0) {
            throw new IllegalArgumentException("Invalid employee ID");
        }
        this.empid = empid;
    }

    public String getEmpname() {
        return empname;
    }

    public void setEmpname(String empname) {
        if (empname == null || empname.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid employee name");
        }
        this.empname = empname.trim();
    }

    public String getMobileno() {
        return mobileno;
    }

    public void setMobileno(String mobileno) {
        this.mobileno = EmployeeValidator.normalizePhone(mobileno);
    }

    public String getEmailid() {
        return emailid;
    }

    public void setEmailid(String emailid) {
        this.emailid = EmployeeValidator.normalizeEmail(emailid);
    }

    public int getProductivityscore() {
        return productivityscore;
    }

    public void setProductivityscore(int productivityscore) {
        if (productivityscore < 0 || productivityscore > 100) {
            throw new IllegalArgumentException("Invalid productivity score");
        }
        this.productivityscore = productivityscore;
    }

    public int getTeamscore() {
        return teamscore;
    }

    public void setTeamscore(int teamscore) {
        if (teamscore < 0 || teamscore > 100) {
            throw new IllegalArgumentException("Invalid teamwork score");
        }
        this.teamscore = teamscore;
    }

    public int getTotalperfscore() {
        return totalperfscore;
    }

    public double getPercentage() {
        return percentage;
    }

    public char getGrade() {
        return grade;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(double basicSalary) {
        if (!Double.isFinite(basicSalary) || basicSalary < 0) {
            throw new IllegalArgumentException("Invalid basic salary");
        }
        this.basicSalary = basicSalary;
    }

    public double getBonusPercentage() {
        return bonusPercentage;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public double getAnnualSalary() {
        return annualSalary;
    }

    public int calcTotalPerfScore() {
        return productivityscore + teamscore;
    }

    public double calcPercentage(int total) {
        return total * 100.0 / TOTAL_PERF_MARKS;
    }

    protected void assignGrade(double percentage) {

        if (percentage > 75) {
            grade = 'A';
        } else if (percentage > 65) {
            grade = 'B';
        } else if (percentage > 55) {
            grade = 'C';
        } else if (percentage > 45) {
            grade = 'D';
        } else if (percentage > 35) {
            grade = 'E';
        } else {
            grade = 'F';
        }
    }

    protected double calculateBonusPercentage() {

        switch (grade) {
            case 'A':
                return 20;
            case 'B':
                return 15;
            case 'C':
                return 10;
            case 'D':
                return 5;
            default:
                return 0;
        }
    }

    protected void setSalaryDetails(double bonusPercentage,
            double monthlySalary) {

        this.bonusPercentage = bonusPercentage;
        this.monthlySalary = monthlySalary;
        this.annualSalary = monthlySalary * 12;
    }

    public abstract void calcSalary();

    public abstract String getEmploymentType();

    public void recalculatePerformance() {

        totalperfscore = calcTotalPerfScore();
        percentage = calcPercentage(totalperfscore);
        assignGrade(percentage);
        calcSalary();
    }

    public String getEmployeeSummary() {

        StringBuilder sb = new StringBuilder();

        sb.append("\nEmployee ID: ").append(empid);
        sb.append("\nEmployee Name: ").append(empname);
        sb.append("\nPhone Number: ").append(mobileno);
        sb.append("\nEmail ID: ").append(emailid);
        sb.append("\nEmployment Type: ").append(getEmploymentType());
        sb.append("\nProductivity Score: ").append(productivityscore);
        sb.append("\nTeamwork Score: ").append(teamscore);
        sb.append("\nTotal Performance Score: ").append(totalperfscore);
        sb.append("\nPercentage: ").append(percentage);
        sb.append("\nGrade: ").append(grade);
        sb.append("\nBasic Salary: ").append(basicSalary);
        sb.append("\nBonus Percentage: ").append(bonusPercentage);
        sb.append("\nMonthly Salary: ").append(monthlySalary);
        sb.append("\nAnnual Salary: ").append(annualSalary);

        return sb.toString();
    }

    public void display() {
        System.out.println(getEmployeeSummary());
    }

    public static int getTotalnoofemp() {
        return totalnoofemp;
    }

    public static void incTotalNoOfEmployees() {
        totalnoofemp++;
    }

    public static void decTotalNoOfEmployees() {
        totalnoofemp--;
    }

    @Override
    public Employee clone() throws CloneNotSupportedException {
        return (Employee) super.clone();
    }
}
