package com.example.demo.Model;

public class Employee {
    private int employeeID;
    private String employeeName;
    private String department;
    private int salary;
    public int getEmployeeID() {
        return employeeID;
    }
    public void setEmployeeID(int employeeID) {
        this.employeeID = employeeID;
    }
    public String getEmployeeName() {
        return employeeName;
    }
    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public int getSalary() {
        return salary;
    }
    public void setSalary(int salary) {
        this.salary = salary;
    }
      @Override 
    public  String toString(){
        return  "ID: " + employeeID +
               ", Name: " + employeeName +
               ", Department: " + department +
               ", Salary: " + salary;
    }

}
