// Author: Mady Pashibin
// Date: 03/08/24
// Purpose: Create a Driver Program to be able to test the
// information from our classes


import java.util.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;

// Driver Program

public class EmployeeApplicationProgram {

    public static void main(String[] args) {

        // Declare Objects

        // Production Worker Objects

        // Calling Overloaded Constructor
        ProductionWorker johnProductionWorker = new ProductionWorker(1, 16.50, "John Smith", "123-A", parseDate("11-15-2005"));

        // Using setter methods
        ProductionWorker joanProductionWorker = new ProductionWorker();
        joanProductionWorker.setEmployeeName("Joan Jones");
        joanProductionWorker.setEmployeeNumber("222-P");
        joanProductionWorker.setHireDate(parseDate("12-12-2005"));
        joanProductionWorker.setShift(2);
        joanProductionWorker.setHourlyPay(18.50);

        // Shift Supervisor Objects

        // Calling Overloaded Constructor
        ShiftSupervisor johnShiftSupervisor = new ShiftSupervisor(48000.0, 6500.0, "John Smith", "123-A", parseDate("11-15-2005"));

        // Using setter methods
        ShiftSupervisor joanShiftSupervisor = new ShiftSupervisor();
        joanShiftSupervisor.setEmployeeName("Joan Jones");
        joanShiftSupervisor.setEmployeeNumber("222-L");
        joanShiftSupervisor.setHireDate(parseDate("12-12-2005"));
        joanShiftSupervisor.setAnnualSalary(55000.0);
        joanShiftSupervisor.setAnnualBonus(8000.0);

        // Team Leader Objects

        // Calling Overloaded Constructor
        TeamLeader johnTeamLeader = new TeamLeader(500.0, 5.0, 2.5, 1, 16.50, "John Smith", "123-A", parseDate("11-15-2005"));

        // Using setter methods
        TeamLeader joanTeamLeader = new TeamLeader();
        joanTeamLeader.setEmployeeName("Joan Jones");
        joanTeamLeader.setEmployeeNumber("222-L");
        joanTeamLeader.setHireDate(parseDate("12-12-2005"));
        joanTeamLeader.setShift(2);
        joanTeamLeader.setHourlyPay(18.50);
        joanTeamLeader.setMonthlyBonus(600.0);
        joanTeamLeader.setRequiredTrainingHours(7.0);
        joanTeamLeader.setAttendedTrainingHours(3.5);

        // Display the data for each object
        System.out.println("Production Worker 1:\n" + johnProductionWorker);
        System.out.println("\nProduction Worker 2:\n" + joanProductionWorker);

        System.out.println("\nShift Supervisor 1:\n" + johnShiftSupervisor);
        System.out.println("\nShift Supervisor 2:\n" + joanShiftSupervisor);

        System.out.println("\nTeam Leader 1:\n" + johnTeamLeader);
        System.out.println("\nTeam Leader 2:\n" + joanTeamLeader);

    }

    // Handle conversion of date from string to date object
    private static Date parseDate(String dateString) {
        try {
            return new SimpleDateFormat("MM-dd-yyyy").parse(dateString);
        } catch (ParseException e) {
            return null;
        }
    }

}
