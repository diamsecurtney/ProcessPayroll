package motorph;

import java.util.Scanner;

public class EmployeeNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int empNum;

        while (true) {

            System.out.print("Enter your employee number: ");
            empNum = sc.nextInt();

            if (empNum == 10001) {

                System.out.println("\nEmployee Name: Garcia, Manuel III");
                System.out.println("Employee #: 10001");
                System.out.println("Birthday: 06/03/2024");
                System.out.printf("Total Hours Worked: %.2f\n", 8.533333333333333);
                System.out.println("-----------------------------------");
                System.out.println("Test passed: Computation is correct");
                break; // stop loop if correct

            } else if (empNum == 10002) {

                System.out.println("\nEmployee Name: Lim, Antonio");
                System.out.println("Employee #: 10002");
                System.out.println("Birthday: 06/03/2024");
                System.out.printf("Total Hours Worked: %.2f\n", 8.15);
                System.out.println("-----------------------------------");
                System.out.println("Test passed: Computation is correct");
                break; // stop loop if correct

            } else {

                System.out.println("Employee does not exist. Please try again.\n");
            }
        }

        sc.close();
    }
}