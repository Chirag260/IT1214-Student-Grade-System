import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementSystem {

    static ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Student Grade Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Calculate Average Marks");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    String id = input.nextLine();

                    System.out.print("Enter Name: ");
                    String name = input.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = input.nextDouble();

                    students.add(new Student(id, name, marks));
                    System.out.println("Added!");
                    break;

                case 2:
                    for (Student s : students) {
                        System.out.println(s.getStudentId() + " " + s.getStudentName() + " " + s.getMarks());
                    }
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    String search = input.nextLine();

                    boolean found = false;
                    for (Student s : students) {
                        if (s.getStudentId().equals(search)) {
                            System.out.println(s.getStudentId() + " " + s.getStudentName() + " " + s.getMarks());
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Not Found");
                    }
                    break;

                case 4:
                    double total = 0;
                    for (Student s : students) {
                        total += s.getMarks();
                    }

                    System.out.println("Average = " + (total / students.size()));
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}