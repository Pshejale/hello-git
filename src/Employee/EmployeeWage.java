package Employee;

public class EmployeeWage {

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        // UC9: Create individual objects for each company
        EmpWageBuilder companyA = new EmpWageBuilder(
                "Company A", 20, 20, 100);

        EmpWageBuilder companyB = new EmpWageBuilder(
                "Company B", 30, 22, 120);

        EmpWageBuilder companyC = new EmpWageBuilder(
                "Company C", 40, 25, 150);

        // UC7: Call the class method without creating an object
        // UC8: Calculate monthly wages for different companies
        // UC9: Call instance methods using company objects
        companyA.calculateMonthlyWage();

        System.out.println("Total Monthly Employee Wage: Rs "
                + companyA.getTotalWage());

        companyB.calculateMonthlyWage();

        System.out.println("Total Monthly Employee Wage: Rs "
                + companyB.getTotalWage());

        companyC.calculateMonthlyWage();

        System.out.println("Total Monthly Employee Wage: Rs "
                + companyC.getTotalWage());

        // UC8: Display monthly wage summary for all companies
        // UC9: Retrieve total wages stored in individual objects
        System.out.println("\n  Monthly Wage Summary  ");

        System.out.println(companyA.getCompany() + ": Rs "
                + companyA.getTotalWage());

        System.out.println(companyB.getCompany() + ": Rs "
                + companyB.getTotalWage());

        System.out.println(companyC.getCompany() + ": Rs "
                + companyC.getTotalWage());
    }
}