package Employee;

import java.util.Random;

public class EmpWageBuilder {

    private static final int IS_ABSENT = 0;
    private static final int IS_FULL_TIME = 1;
    private static final int IS_PART_TIME = 2;

    private static final int FULL_TIME_HOURS = 8;
    private static final int PART_TIME_HOURS = 8;

    // UC9: Instance variables for each company
    private final String company;
    private final int wagePerHour;
    private final int workingDaysPerMonth;
    private final int monthlyWorkingHours;

    private int totalWage;

    // UC9: Constructor to initialize company details
    public EmpWageBuilder(String company,
                          int wagePerHour,
                          int workingDaysPerMonth,
                          int monthlyWorkingHours) {

        this.company = company;
        this.wagePerHour = wagePerHour;
        this.workingDaysPerMonth = workingDaysPerMonth;
        this.monthlyWorkingHours = monthlyWorkingHours;
    }

    // UC1 and UC3: Check employee attendance
    public static int checkAttendance() {

        Random random = new Random();
        return random.nextInt(3);
    }

    // UC2: Calculate daily employee wage
    // UC8: Pass wage per hour as a parameter
    // UC9: Use instance variable for wage per hour
    public int calculateDailyWage(int workingHours) {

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
    // UC9: Compute monthly wage using instance variables
    public int calculateMonthlyWage() {

        totalWage = 0;
        int totalWorkingHours = 0;

        System.out.println("\nCompany: " + company);

        for (int day = 1; day <= workingDaysPerMonth; day++) {

            System.out.println("\nDay " + day);

            int attendance = checkAttendance();
            int workingHours = getWorkingHours(attendance);
            int dailyWage = calculateDailyWage(workingHours);
            totalWorkingHours += workingHours;
            totalWage += dailyWage;

            if(totalWorkingHours >= monthlyWorkingHours){
                int lastDayHours = monthlyWorkingHours - (totalWorkingHours - workingHours);
                int lastdaywage = calculateDailyWage(lastDayHours);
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

    // UC9: Retrieve the saved total wage
    public int getTotalWage() {
        return totalWage;
    }

    // UC9: Retrieve the company name
    public String getCompany() {
        return company;
    }
}