
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student[] s = new Student[100];

        int count = 0;
        int choice;

        do {

            System.out.println("\n1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Marks");
            System.out.println("5. Find Topper");
            System.out.println("6. Passed Students");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1: {
                    if (count == 100) {
                        System.out.println("Array is full");
                        break;
                    }

                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    boolean duplicate = false;

                    for (int i = 0; i < count; i++) {
                        if (s[i].getId() == id) {
                            duplicate = true;
                        }
                    }

                    if (id <= 0 || duplicate) {
                        System.out.println("Invalid or duplicate ID");
                        break;
                    }

                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();

                    if (name.trim().isEmpty() ||
                        dept.trim().isEmpty() ||
                        marks < 0 || marks > 100) {

                        System.out.println("Invalid details");
                        break;
                    }

                    s[count] = new Student(id, name, dept, marks);

                    count++;

                    System.out.println("Student added successfully");

                    break;
                }

                case 2: {
                    if (count == 0) {
                        System.out.println("No students found");
                    } else {
                        for (int i = 0; i < count; i++) {
                            s[i].display();
                            System.out.println("----------");
                        }
                    }
                    break;
                }

                case 3: {
                    System.out.print("Enter ID to search: ");
                    int id = sc.nextInt();

                    boolean found = false;

                    for (int i = 0; i < count; i++) {
                        if (s[i].getId() == id) {
                            s[i].display();
                            found = true;
                            break;
                        }
                    }

                    if (found == false) {
                        System.out.println("Student not found");
                    }

                    break;
                }

                case 4: {
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    boolean found = false;

                    for (int i = 0; i < count; i++) {
                        if (s[i].getId() == id) {

                            System.out.print("Enter new marks: ");
                            int marks = sc.nextInt();

                            if (marks >= 0 && marks <= 100) {
                                s[i].setMarks(marks);
                                System.out.println("Marks updated");
                            } else {
                                System.out.println("Invalid marks");
                            }

                            found = true;
                            break;
                        }
                    }

                    if (found == false) {
                        System.out.println("Student not found");
                    }

                    break;
                }

                case 5: {
                    if (count == 0) {
                        System.out.println("No students found");
                        break;
                    }

                    int max = 0;

                    for (int i = 1; i < count; i++) {
                        if (s[i].getMarks() > s[max].getMarks()) {
                            max = i;
                        }
                    }

                    System.out.println("Topper Details:");
                    s[max].display();

                    break;
                }

                case 6: {
                    boolean passed = false;

                    for (int i = 0; i < count; i++) {
                        if (s[i].getMarks() >= 40) {
                            s[i].display();
                            passed = true;
                        }
                    }

                    if (passed == false) {
                        System.out.println("No students passed");
                    }

                    break;
                }

                case 7:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 7);

        sc.close();
    }
}
