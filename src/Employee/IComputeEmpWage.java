package Employee;

// UC11: Interface for managing employee wages
public interface IComputeEmpWage {

    void addCompanyEmpWage(String company,
                           int wagePerHour,
                           int workingDaysPerMonth,
                           int monthlyWorkingHours);

    void computeEmpWage();

    void displayWages();
}