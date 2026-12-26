package Employee;

public class CompanyEmpWage {

    // UC9: Instance variables for each company
    private final String company;
    private final int wagePerHour;
    private final int workingDaysPerMonth;
    private final int monthlyWorkingHours;

    private int totalWage;

    // UC9: Constructor to initialize company details
    // UC10: Initialize individual company objects
    public CompanyEmpWage(String company,
                          int wagePerHour,
                          int workingDaysPerMonth,
                          int monthlyWorkingHours) {

        this.company = company;
        this.wagePerHour = wagePerHour;
        this.workingDaysPerMonth = workingDaysPerMonth;
        this.monthlyWorkingHours = monthlyWorkingHours;
    }

    // UC9: Retrieve the company name
    public String getCompany() {
        return company;
    }

    // UC10: Retrieve company configuration
    public int getWagePerHour() {
        return wagePerHour;
    }

    public int getWorkingDaysPerMonth() {
        return workingDaysPerMonth;
    }

    public int getMonthlyWorkingHours() {
        return monthlyWorkingHours;
    }

    // UC9: Retrieve the saved total wage
    public int getTotalWage() {
        return totalWage;
    }

    // UC10: Store calculated total wage
    public void setTotalWage(int totalWage) {
        this.totalWage = totalWage;
    }
}