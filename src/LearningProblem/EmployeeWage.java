package LearningProblem;

import java.util.Random;

public class EmployeeWage {

    private static final int IS_PRESENT = 1;
    private static final int WAGE_PER_HOUR = 20;
    private static final int FULL_TIME_HOURS = 8;

    // UC1: Check employee attendance
    public boolean checkAttendance() {

        Random random = new Random();
        int attendance = random.nextInt(2);

        return attendance == IS_PRESENT;
    }

    // UC2: Calculate daily employee wage
    public int calculateDailyWage(int workingHours) {

        return workingHours * WAGE_PER_HOUR;
    }

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        EmployeeWage employee = new EmployeeWage();

        int workingHours = 0;

        if (employee.checkAttendance()) {

            System.out.println("Employee is Present");
            workingHours = FULL_TIME_HOURS;

        } else {

            System.out.println("Employee is Absent");
        }

        int dailyWage = employee.calculateDailyWage(workingHours);

        System.out.println("Working Hours: " + workingHours);
        System.out.println("Daily Employee Wage: Rs " + dailyWage);
    }
}