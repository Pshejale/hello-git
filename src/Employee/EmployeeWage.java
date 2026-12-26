package Employee;

import java.util.Scanner;

public class EmployeeWage {

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        // UC10: Create a single builder object
        // UC11: Use interface reference for builder object
        IComputeEmpWage empWageBuilder = new EmpWageBuilder();

        // UC9: Create individual objects for each company
        // UC10: Add multiple companies to the builder
        empWageBuilder.addCompanyEmpWage(
                "Company A", 20, 20, 100);

        empWageBuilder.addCompanyEmpWage(
                "Company B", 30, 22, 120);

        empWageBuilder.addCompanyEmpWage(
                "Company C", 40, 25, 150);

        // UC7: Call the class method without creating an object
        // UC8: Calculate monthly wages for different companies
        // UC9: Call instance methods using company objects
        // UC10: Compute wages using a single builder object
        empWageBuilder.computeEmpWage();

        // UC8: Display monthly wage summary for all companies
        // UC9: Retrieve total wages stored in individual objects
        // UC10: Display wages of all companies
        empWageBuilder.displayWages();

        // UC14: Accept company name from user
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.print("\nEnter company name or Exit: ");
            String company = sc.nextLine().trim();

            if (company.equalsIgnoreCase("Exit")) {
                System.out.println("Exiting Employee Wage Program");
                break;
            }

            // UC14: Retrieve stored total wage for the company
            int totalWage = empWageBuilder.getTotalWage(company);

            if (totalWage == -1) {
                System.out.println("Company not found.");
            } else {
                System.out.println("Total Employee Wage for "
                        + company + ": Rs " + totalWage);
            }
        }

        sc.close();
    }
}