import java.util.Scanner;

public class Main1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO dao = new StudentDAO();

        int c;

        do {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");

            System.out.println("1. Add Student");

            System.out.println("2. View Students");

            System.out.println("3. Update Student");

            System.out.println("4. Delete Student");

            System.out.println("5. Exit");

            System.out.print("Enter Your Choice: ");

            c = sc.nextInt();

            switch (c) {

                case 1:
                    dao.insertStudent();
                    break;

                case 2:
                    dao.displayStudents();
                    break;

                case 3:
                    dao.updateStudent();
                    break;

                case 4:
                    dao.deleteStudent();
                    break;
                default:
                    System.out.println("Invalid Choice");
            }

        } while (c != 5);

        sc.close();
    }
}