// Author: Mady Pashibin
// Date: 03/05/24
// Purpose: Create a Shift Supervisor Class to store our shift supervisor information
// for our UML Diagram to practice demonstrating inheritance

import java.text.DecimalFormat;
import java.util.Date;
public class ShiftSupervisor extends Employee {

    // Attributes
    private double annualSalary;
    private double annualBonus;

    // Default Constructor

    public ShiftSupervisor() {
        annualSalary = 0;
        annualBonus = 0;
    }

    // Overloaded Constructor

    public ShiftSupervisor(double annualSalary, double annualBonus, String employeeName, String employeeNumber, Date hireDate) {
        super(employeeName, employeeNumber, hireDate); // Invoke the overloaded constructor in the Employee Class
        this.annualSalary = annualSalary;
        this.annualBonus = annualBonus;
    }

    // Methods

    public double getAnnualSalary() {
        return annualSalary;
    }

    public void setAnnualSalary(double annualSalary) {
        this.annualSalary= annualSalary;
    }

    public double getAnnualBonus() {
        return annualBonus;
    }

    public void setAnnualBonus(double annualBonus) {
        this.annualBonus = annualBonus;
    }

    // Override Method

    @Override
    public String toString() {

        // Create a DecimalFormat object for dollar formatting
        DecimalFormat dollar = new DecimalFormat("#,##0.00");

        // Get the superclass' toString result
        String str = super.toString();

        // Append supervisor data to the string
        str += ("\nAnnual Salary: $" + dollar.format(annualSalary));

        str += ("\nProduction Bonus: $" + dollar.format(annualBonus));

        return str; // Return the string value of shift supervisor information so that it can be displayed
    }
}
