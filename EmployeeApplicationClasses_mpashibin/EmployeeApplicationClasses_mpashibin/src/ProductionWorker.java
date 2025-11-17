// Author: Mady Pashibin
// Date: 03/05/24
// Purpose: Create a Production Worker Class to store our production worker
// information for our UML Diagram to practice demonstrating inheritance

import java.text.DecimalFormat;
import java.util.Date;

public class ProductionWorker extends Employee {

    // Define constants for shift times
    private static final int DAY_SHIFT = 1;
    private static final int NIGHT_SHIFT = 2;

    // Attributes
    private int shift;
    private double hourlyPay;

    // Default Constructor

    protected ProductionWorker() {
        shift = 0;
        hourlyPay = 0;
    }

    // Overloaded Constructor

    protected ProductionWorker(int shift, double hourlyPay, String employeeName, String employeeNumber, Date hireDate) {
        super(employeeName, employeeNumber, hireDate); // Invoke the overloaded constructor in Employee Class
        this.shift = shift;
        this.hourlyPay = hourlyPay;
    }

    // Methods

    protected int getShift() {
        return shift;
    }

    protected void setShift(int shift) {
        this.shift = shift;
    }

    protected double getHourlyPay() {
        return hourlyPay;
    }

    protected void setHourlyPay(double hourlyPay) {
        this.hourlyPay = hourlyPay;
    }

    // Override Method

    @Override
    public String toString() {

        int DAY_SHIFT = 1;
        int NIGHT_SHIFT = 2;

        DecimalFormat dollar = new DecimalFormat("#,##0.00");

        String str = super.toString();

        str += "\nShift: ";

        if (shift == DAY_SHIFT)
            str += "Day";
        else if (shift == NIGHT_SHIFT)
            str += "Night";
        else
            str += "INVALID SHIFT NUMBER";

        str += ("\nHourly Pay Rate: $" + dollar.format(hourlyPay));

        return str; // Return the string value of shift information so that it can be displayed
    }
}
