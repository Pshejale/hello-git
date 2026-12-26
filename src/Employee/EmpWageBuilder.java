package Employee;

import java.util.Random;
import java.util.ArrayList;
import java.util.HashMap;

// UC11: Implement employee wage computation interface
public class EmpWageBuilder implements IComputeEmpWage {

    private static final int IS_ABSENT = 0;
    private static final int IS_FULL_TIME = 1;
    private static final int IS_PART_TIME = 2;

    private static final int FULL_TIME_HOURS = 8;
    private static final int PART_TIME_HOURS = 8;

    // UC10: Store multiple company objects using an array
    // UC12: Refactor array into ArrayList
    private final ArrayList<CompanyEmpWage> companies =
            new ArrayList<>();

    // UC14: Store company objects using company name as key
    private final HashMap<String, CompanyEmpWage> companyMap =
            new HashMap<>();

    // UC10: Add a new company to the array
    // UC11: Implement interface method
    // UC12: Add a new company using ArrayList
    @Override
    public void addCompanyEmpWage(String company,
                                  int wagePerHour,
                                  int workingDaysPerMonth,
                                  int monthlyWorkingHours) {

        // UC14: Prevent duplicate company names
        if (companyMap.containsKey(company)) {
            System.out.println("Company already exists.");
            return;
        }

        CompanyEmpWage companyEmpWage = new CompanyEmpWage(
                company, wagePerHour,
                workingDaysPerMonth, monthlyWorkingHours);

        companies.add(companyEmpWage);

        // UC14: Add company object to HashMap
        companyMap.put(company, companyEmpWage);
    }

    // UC1 and UC3: Check employee attendance
    public static int checkAttendance() {

        Random random = new Random();
        return random.nextInt(3);
    }

    // UC2: Calculate daily employee wage
    // UC8: Pass wage per hour as a parameter
    // UC9: Use instance variable for wage per hour
    // UC10: Calculate daily wage using company object
    public int calculateDailyWage(int workingHours,
                                  CompanyEmpWage company) {

        return workingHours * company.getWagePerHour();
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
    // UC10: Compute monthly wage using CompanyEmpWage object
    public int calculateMonthlyWage(CompanyEmpWage company) {

        int totalWage = 0;
        int totalWorkingHours = 0;

        // UC13: Reset daily wage records before calculation
        company.clearDailyWages();

        int workingDaysPerMonth =
                company.getWorkingDaysPerMonth();

        int monthlyWorkingHours =
                company.getMonthlyWorkingHours();

        System.out.println("\nCompany: " + company.getCompany());

        for (int day = 1; day <= workingDaysPerMonth; day++) {

            System.out.println("\nDay " + day);

            int attendance = checkAttendance();
            int workingHours = getWorkingHours(attendance);
            int dailyWage = calculateDailyWage(workingHours, company);
            totalWorkingHours += workingHours;
            totalWage += dailyWage;

            if(totalWorkingHours >= monthlyWorkingHours){
                int lastDayHours = monthlyWorkingHours - (totalWorkingHours - workingHours);
                int lastdaywage = calculateDailyWage(lastDayHours, company);
                totalWage=(totalWage - dailyWage + lastdaywage);
                totalWorkingHours = monthlyWorkingHours;

                // UC13: Store adjusted wage for the last working day
                company.addDailyWage(lastdaywage);

                System.out.println("Working Hours: " + lastDayHours);
                System.out.println("Daily Wage: Rs " + lastdaywage);
                System.out.println("Maximum working hours reached.");
                break;
            }

            // UC13: Store the daily wage
            company.addDailyWage(dailyWage);

            System.out.println("Working Hours: " + workingHours);
            System.out.println("Daily Wage: Rs " + dailyWage);
        }

        System.out.println("\nTotal Working Hours: " + totalWorkingHours);

        return totalWage;
    }

    // UC10: Compute employee wages for all companies
    // UC11: Implement interface method
    // UC12: Iterate through companies using ArrayList
    @Override
    public void computeEmpWage() {

        for (CompanyEmpWage company : companies) {

            int totalWage = calculateMonthlyWage(company);

            company.setTotalWage(totalWage);

            System.out.println("Total Monthly Employee Wage: Rs "
                    + company.getTotalWage());
        }
    }

    // UC10: Display total wages for all companies
    // UC11: Implement interface method
    // UC12: Display company wages using ArrayList
    @Override
    public void displayWages() {

        System.out.println("\n  Monthly Wage Summary  ");

        for (CompanyEmpWage company : companies) {

            System.out.println(company.getCompany()
                    + ": Rs " + company.getTotalWage());

            // UC13: Display all stored daily wages
            System.out.println("Daily Wages: "
                    + company.getDailyWages());

            System.out.println();
        }
    }

    // UC14: Retrieve total employee wage using company name
    @Override
    public int getTotalWage(String company) {

        CompanyEmpWage companyEmpWage = companyMap.get(company);

        if (companyEmpWage == null) {
            return -1;
        }

        return companyEmpWage.getTotalWage();
    }
}