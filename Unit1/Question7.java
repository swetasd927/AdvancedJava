//throw exception if output is not CSIT

import java.util.Scanner;

// User-defined exception
class FacultyException extends Exception {
    FacultyException(String msg) {
        super(msg);
    }
}

public class Question7 {

    static void checkFaculty(String faculty) throws FacultyException {
        if (!faculty.equals("CSIT")) {
            throw new FacultyException("Only CSIT is accepted");
        }

        System.out.println("Valid Faculty");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter faculty: ");
        String faculty = sc.nextLine();

        try {
            checkFaculty(faculty);
        } catch (FacultyException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Program executed");
        }

        sc.close();
    }
}