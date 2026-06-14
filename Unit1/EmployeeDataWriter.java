//Write a program that reads data of employees from the keyboard 
//and write it into the file emp.doc using proper exception handling 
//with try…catch blocks.

import java.io.FileWriter;
import java.util.Scanner;

public class EmployeeDataWriter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            FileWriter fw = new FileWriter("emp.doc");

            System.out.print("Enter number of employees: ");
            int n = sc.nextInt();
            sc.nextLine();

            for (int i = 1; i <= n; i++) {

                System.out.print("Employee ID: ");
                String id = sc.nextLine();

                System.out.print("Employee Name: ");
                String name = sc.nextLine();

                fw.write("ID: " + id + "\n");
                fw.write("Name: " + name + "\n\n");
            }

            fw.close();

            System.out.println("Data written to emp.doc");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}