package LearningProblem;

import java.util.Random;

public class EmployeeWage {

    private static final int IS_ABSENT = 0;
    private static final int IS_FULL_TIME = 1;
    private static final int IS_PART_TIME = 2;

    private static final int WAGE_PER_HOUR = 20;
    private static final int FULL_TIME_HOURS = 8;
    private static final int PART_TIME_HOURS = 8;

    private static final int WORKING_DAYS_PER_MONTH = 20;
    private static final int Monthly_Working_Hours = 100;

    // UC1 and UC3: Check employee attendance
    public static int checkAttendance() {

        Random random = new Random();
        return random.nextInt(3);
    }

    // UC2: Calculate daily employee wage
    public static int calculateDailyWage(int workingHours) {

        return workingHours * WAGE_PER_HOUR;
    }

    // UC4: Determine working hours using switch-case
    public static int getWorkingHours(int attendance) {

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

    // UC5: Calculate monthly employee wage
    // UC7: Compute employee wage using class method
    public static int calculateMonthlyWage() {

        int totalWage = 0;
        int totalWorkingHours = 0;

        for (int day = 1; day <= WORKING_DAYS_PER_MONTH; day++) {

            System.out.println("\nDay " + day);

            int attendance = checkAttendance();
            int workingHours = getWorkingHours(attendance);
            int dailyWage = calculateDailyWage(workingHours);
            totalWorkingHours += workingHours;
            totalWage += dailyWage;

            if(totalWorkingHours >= Monthly_Working_Hours){
                int lastDayHours = Monthly_Working_Hours - (totalWorkingHours - workingHours);
                int lastdaywage = calculateDailyWage(lastDayHours);
                totalWage=(totalWage - dailyWage + lastdaywage);
                totalWorkingHours = Monthly_Working_Hours;
                System.out.println("Working Hours: " + lastDayHours);
                System.out.println("Daily Wage: Rs " + lastdaywage);
                System.out.println("Maximum working hours reached.");
                break;
            }

            System.out.println("Working Hours: " + workingHours);
            System.out.println("Daily Wage: Rs " + dailyWage);
        }

        System.out.println("\nTotal Working Hours: " + totalWorkingHours);

        return totalWage;
    }

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        // UC7: Call the class method without creating an object
        int monthlyWage = EmployeeWage.calculateMonthlyWage();

        System.out.println("Total Monthly Employee Wage: Rs " + monthlyWage);
    }
}