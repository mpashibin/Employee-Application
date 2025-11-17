// Author: Mady Pashibin
// Date: 03/05/24
// Purpose: Create an Employee Class to store our employee information
// for our UML Diagram to practice demonstrating inheritance

import java.util.Date;
public class Employee {

    // Attributes
    private String employeeName;
    private String employeeNumber;
    private Date hireDate;

    // Default Constructor

    protected Employee() {
        employeeName = "";
        employeeNumber = "";
        hireDate = new Date(); // Initialize hire date as the current date
    }

    // Overloaded Constructor

    protected Employee(String employeeName, String employeeNumber, Date hireDate) {
        this.employeeName = employeeName;
        this.employeeNumber = employeeNumber;
        this.hireDate = hireDate;
    }

    // Methods

    protected String getEmployeeName() {
        return employeeName;
    }

    protected void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    protected String getEmployeeNumber() {
        return employeeNumber;
    }

    protected void setEmployeeNumber(String employeeNumber) { this.employeeNumber = employeeNumber; }

    protected Date getHireDate() {
        return hireDate;
    }

    protected void setHireDate(Date hireDate) {
        this.hireDate = hireDate;
    }

    // Validate Employee Number Method
    protected boolean isValidEmployeeNumber(String empNumber) {
        boolean status = true;

        if (empNumber.length() != 5) {
            status = false;
        } else {
            if (!Character.isDigit(empNumber.charAt(0)) || // Validate that character 1 is a digit
                    !Character.isDigit(empNumber.charAt(1)) || // Validate that character 2 is a digit
                    !Character.isDigit(empNumber.charAt(2)) || // Validate that character 3 is a digit
                    empNumber.charAt(3) != '-' || // Validate that character 4 is a hyphen
                    Character.getNumericValue(empNumber.charAt(4)) < 10 || // Validate that character 5 is between A-M
                    Character.getNumericValue(empNumber.charAt(4)) > 22) {
                status = false;
            }
        }

        return status;
    }

    // Override Method

    @Override
    public String toString() {

        String str = "Name: " + employeeName + "\nEmployee Number: ";
        if (!isValidEmployeeNumber(employeeNumber))
            str +="INVALID EMPLOYEE NUMBER";
        else
            str += employeeNumber;
        str += ("\nHire Date: " + hireDate);

        return str; // Return the string value of employee information so that it can be displayed
    }
}
