package LearningProblem;

import java.util.Random;

public class EmployeeWage {

    private static final int IS_ABSENT = 0;
    private static final int IS_FULL_TIME = 1;
    private static final int IS_PART_TIME = 2;

    private static final int WAGE_PER_HOUR = 20;
    private static final int FULL_TIME_HOURS = 8;
    private static final int PART_TIME_HOURS = 8;

    // UC1 and UC3: Check employee attendance
    public int checkAttendance() {

        Random random = new Random();
        return random.nextInt(3);
    }

    // UC2: Calculate daily employee wage
    public int calculateDailyWage(int workingHours) {

        return workingHours * WAGE_PER_HOUR;
    }

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        EmployeeWage employee = new EmployeeWage();

        int attendance = employee.checkAttendance();
        int workingHours = 0;

        // UC3: Full-time and part-time attendance
        if (attendance == IS_FULL_TIME) {

            System.out.println("Employee is Full Time");
            workingHours = FULL_TIME_HOURS;

        } else if (attendance == IS_PART_TIME) {

            System.out.println("Employee is Part Time");
            workingHours = PART_TIME_HOURS;

        } else if (attendance == IS_ABSENT) {

            System.out.println("Employee is Absent");
        }

        int dailyWage = employee.calculateDailyWage(workingHours);

        System.out.println("Working Hours: " + workingHours);
        System.out.println("Daily Employee Wage: Rs " + dailyWage);
    }
}