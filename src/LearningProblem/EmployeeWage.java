package LearningProblem;

import java.util.Random;

public class EmployeeWage {

    private static final int IS_PRESENT = 1;

    // UC1: Check employee attendance
    public boolean checkAttendance() {

        Random random = new Random();
        int attendance = random.nextInt(2);

        return attendance == IS_PRESENT;
    }

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        EmployeeWage employee = new EmployeeWage();

        if (employee.checkAttendance()) {
            System.out.println("Employee is Present");
        } else {
            System.out.println("Employee is Absent");
        }
    }
}