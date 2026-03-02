package motorph;

import java.util.Scanner;

public class ProcessPayRoll {

    static Scanner sc = new Scanner(System.in);

    // Sample employee data
    static int[] empNumbers = {10001, 10002};
    static String[] empNames = {"Garcia, Manuel III", "Lim, Antonio"};
    static String[] birthdays = {"01/15/1990", "05/20/1988"};
    static double hourlyRate = 500;

    public static void main(String[] args) {

        while (true) {

            System.out.println("\nDisplay options:");
            System.out.println("1. Process Payroll");
            System.out.println("2. Exit the program");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                processPayrollMenu();
            } else if (choice == 2) {
                System.out.println("Program exited.");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }

    static void processPayrollMenu() {

        while (true) {

            System.out.println("\nDisplay sub-options:");
            System.out.println("1. One employee");
            System.out.println("2. All employees");
            System.out.println("3. Back to main menu");
            System.out.print("Enter option: ");

            int option = sc.nextInt();

            switch (option) {

                case 1:
                    processOneEmployee();
                    break;

                case 2:
                    processAllEmployees();
                    break;

                case 3:
                    return; // go back to main menu

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    static void processOneEmployee() {

        while (true) {

            System.out.print("\nEnter employee number: ");
            int empNum = sc.nextInt();

            int index = findEmployee(empNum);

            if (index == -1) {
                System.out.println("Employee number does not exist. Please try again.");
            } else {
                displayPayroll(index);
                break; // stop retry if found
            }
        }
    }

    static void processAllEmployees() {
        for (int i = 0; i < empNumbers.length; i++) {
            displayPayroll(i);
            System.out.println("----------------------------------");
        }
    }

    static int findEmployee(int empNum) {
        for (int i = 0; i < empNumbers.length; i++) {
            if (empNumbers[i] == empNum) {
                return i;
            }
        }
        return -1;
    }

    static void displayPayroll(int index) {

        double firstCutoffHours = 80;
        double secondCutoffHours = 85;

        double firstGross = firstCutoffHours * hourlyRate;
        double secondGross = secondCutoffHours * hourlyRate;

        double sss = 1000;
        double philhealth = 500;
        double pagibig = 200;
        double tax = 1500;

        double totalDeductions = sss + philhealth + pagibig + tax;
        double secondNet = secondGross - totalDeductions;

        System.out.println("\nEmployee #: " + empNumbers[index]);
        System.out.println("Employee Name: " + empNames[index]);
        System.out.println("Birthday: " + birthdays[index]);

        System.out.println("\nCutoff Date: June 1 to June 15");
        System.out.println("Total Hours Worked: " + firstCutoffHours);
        System.out.println("Gross Salary: " + firstGross);
        System.out.println("Net Salary: " + firstGross);

        System.out.println("\nCutoff Date: June 16 to June 30");
        System.out.println("Total Hours Worked: " + secondCutoffHours);
        System.out.println("Gross Salary: " + secondGross);

        System.out.println("Each Deduction:");
        System.out.println("SSS: " + sss);
        System.out.println("PhilHealth: " + philhealth);
        System.out.println("Pag-IBIG: " + pagibig);
        System.out.println("Tax: " + tax);
        System.out.println("Total Deductions: " + totalDeductions);
        System.out.println("Net Salary: " + secondNet);
    }
}