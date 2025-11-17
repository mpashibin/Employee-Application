// Author: Mady Pashibin
// Date: 03/05/24
// Purpose: Create a Team Leader Class to store our team leader
// information for our UML Diagram to practice demonstrating inheritance

import java.text.DecimalFormat;
import java.util.Date;
public class TeamLeader extends ProductionWorker{

    // Attributes
    private double monthlyBonus;
    private double requiredTrainingHours;
    private double attendedTrainingHours;

    // Default Constructor

    public TeamLeader() {
        monthlyBonus = 0;
        requiredTrainingHours = 0;
        attendedTrainingHours = 0;
    }

    // Overloaded Constructor

    public TeamLeader(double monthlyBonus, double requiredTrainingHours, double attendedTrainingHours, int shift, double hourlyPay, String employeeName, String employeeNumber, Date hireDate) {
        super(shift, hourlyPay, employeeName, employeeNumber, hireDate); // Invoke the overloaded constructor in the Production Worker Class
        this.monthlyBonus = monthlyBonus;
        this.requiredTrainingHours = requiredTrainingHours;
        this.attendedTrainingHours = attendedTrainingHours;
    }

    // Methods

    public double getMonthlyBonus() {
        return monthlyBonus;
    }

    public void setMonthlyBonus(double monthlyBonus) {
        this.monthlyBonus = monthlyBonus;
    }

    public double getRequiredTrainingHours() {
        return requiredTrainingHours;
    }

    public void setRequiredTrainingHours(double requiredTrainingHours) {
        this.requiredTrainingHours = requiredTrainingHours; }

    public double getAttendedTrainingHours() {
        return attendedTrainingHours;
    }

    public void setAttendedTrainingHours(double attendedTrainingHours) {
        this.attendedTrainingHours = attendedTrainingHours; }

    // Override Method

    @Override
    public String toString() {

        // Create a DecimalFormat object for dollar formatting
        DecimalFormat dollar = new DecimalFormat(("#,##0.00"));

        // Get the superclass' toString result and store it in str
        String str = super.toString();

        // Append the team leader data to the string
        str += ("\nMonthly Bonus: $" + dollar.format(monthlyBonus));

        str += ("\nRequired Training Hours: " + requiredTrainingHours);

        str += ("\nTraining Hours Attended: " + attendedTrainingHours);

        return str; // Return the string value of team leader information so that it can be displayed
    }
}
