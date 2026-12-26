package LearningProblem;

import java.util.Random;

public class EmployeeWage {

    private static final int IS_ABSENT = 0;
    private static final int IS_FULL_TIME = 1;
    private static final int IS_PART_TIME = 2;

    private static final int FULL_TIME_HOURS = 8;
    private static final int PART_TIME_HOURS = 8;

    // UC1 and UC3: Check employee attendance
    public static int checkAttendance() {

        Random random = new Random();
        return random.nextInt(3);
    }

    // UC2: Calculate daily employee wage
    // UC8: Pass wage per hour as a parameter
    public static int calculateDailyWage(int workingHours, int wagePerHour) {

        return workingHours * wagePerHour;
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
    // UC8: Compute employee wage for multiple companies
    public static int calculateMonthlyWage(String company,
                                           int wagePerHour,
                                           int workingDaysPerMonth,
                                           int monthlyWorkingHours) {

        int totalWage = 0;
        int totalWorkingHours = 0;

        System.out.println("\nCompany: " + company);

        for (int day = 1; day <= workingDaysPerMonth; day++) {

            System.out.println("\nDay " + day);

            int attendance = checkAttendance();
            int workingHours = getWorkingHours(attendance);
            int dailyWage = calculateDailyWage(workingHours, wagePerHour);
            totalWorkingHours += workingHours;
            totalWage += dailyWage;

            if(totalWorkingHours >= monthlyWorkingHours){
                int lastDayHours = monthlyWorkingHours - (totalWorkingHours - workingHours);
                int lastdaywage = calculateDailyWage(lastDayHours, wagePerHour);
                totalWage=(totalWage - dailyWage + lastdaywage);
                totalWorkingHours = monthlyWorkingHours;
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
        // UC8: Calculate monthly wages for different companies
        int monthlyWage = EmployeeWage.calculateMonthlyWage(
                "Company A", 20, 20, 100);

        System.out.println("Total Monthly Employee Wage: Rs " + monthlyWage);

        int companyBWage = EmployeeWage.calculateMonthlyWage(
                "Company B", 30, 22, 120);

        System.out.println("Total Monthly Employee Wage: Rs " + companyBWage);

        int companyCWage = EmployeeWage.calculateMonthlyWage(
                "Company C", 40, 25, 150);

        System.out.println("Total Monthly Employee Wage: Rs " + companyCWage);

        // UC8: Display monthly wage summary for all companies
        System.out.println("\n  Monthly Wage Summary  ");
        System.out.println("Company A: Rs " + monthlyWage);
        System.out.println("Company B: Rs " + companyBWage);
        System.out.println("Company C: Rs " + companyCWage);
    }
}