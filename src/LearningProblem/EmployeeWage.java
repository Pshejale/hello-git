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

    // UC4: Calculate working hours using switch-case
    public int getWorkingHours(int attendance) {

        switch (attendance) {

            case IS_FULL_TIME:
                System.out.println("Employee is Full Time");
                return FULL_TIME_HOURS;

            case IS_PART_TIME:
                System.out.println("Employee is Part Time");
                return PART_TIME_HOURS;

            case IS_ABSENT:
            default:
                System.out.println("Employee is Absent");
                return 0;
        }
    }

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        EmployeeWage employee = new EmployeeWage();

        int attendance = employee.checkAttendance();

        int workingHours = employee.getWorkingHours(attendance);

        int dailyWage = employee.calculateDailyWage(workingHours);

        System.out.println("Working Hours: " + workingHours);
        System.out.println("Daily Employee Wage: Rs " + dailyWage);
    }
}