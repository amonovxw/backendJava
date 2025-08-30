import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the education name: ");
        String educationName = scanner.nextLine();
        Education education = new Education(educationName);

        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Show Education Name");
            System.out.println("2. Show All Groups");
            System.out.println("3. Show All Students");
            System.out.println("4. Add Group");
            System.out.println("5. Add Student");
            System.out.println("6. Add Payment");
            System.out.println("7. Delete Student");
            System.out.println("8. Show Student Payments");
            System.out.println("0. Exit");
            System.out.print("Command: ");

            int command;
            try {
                command = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter only numeric values!");
                continue;
            }

            switch (command) {
                case 1 -> System.out.println("Education Name: " + educationName);
                case 2 -> education.printAllGroups();
                case 3 -> {
                    Group group = selectGroup(scanner, education);
                    if (group != null) group.printAllStudents();
                }
                case 4 -> {
                    System.out.print("Enter group name: ");
                    String groupName = scanner.nextLine();
                    education.addGroup(groupName);
                }
                case 5 -> {
                    Group group = selectGroup(scanner, education);
                    if (group != null) {
                        System.out.print("Enter student name: ");
                        String studentName = scanner.nextLine();
                        System.out.print("Enter email: ");
                        String email = scanner.nextLine();
                        System.out.print("Enter age: ");
                        int age = Integer.parseInt(scanner.nextLine());
                        System.out.print("Enter phone number: ");
                        String phone = scanner.nextLine();
                        group.addStudent(studentName, email, age, phone);
                    }
                }
                case 6 -> {
                    Group group = selectGroup(scanner, education);
                    if (group != null && !group.students.isEmpty()) {
                        Student student = selectStudent(scanner, group);
                        if (student != null) {
                            System.out.print("Enter payment amount: ");
                            int amount = Integer.parseInt(scanner.nextLine());
                            System.out.print("Enter payment type (Cash/Bank/Card): ");
                            String type = scanner.nextLine();
                            student.addPayment(amount, type);
                        }
                    } else {
                        System.out.println("No students available in this group.");
                    }
                }
                case 7 -> {
                    Group group = selectGroup(scanner, education);
                    if (group != null && !group.students.isEmpty()) {
                        Student student = selectStudent(scanner, group);
                        if (student != null) {
                            group.deleteStudent(student);
                        }
                    } else {
                        System.out.println("No students available to delete.");
                    }
                }
                case 8 -> {
                    Group group = selectGroup(scanner, education);
                    if (group != null && !group.students.isEmpty()) {
                        Student student = selectStudent(scanner, group);
                        if (student != null) student.showPayments();
                    } else {
                        System.out.println("No students available.");
                    }
                }
                case 0 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid command!");
            }
        }
    }

    private static Group selectGroup(Scanner scanner, Education education) {
        if (education.groups.isEmpty()) {
            System.out.println("No groups available!");
            return null;
        }
        System.out.println("Select a group:");
        education.printAllGroups();
        int groupIndex = Integer.parseInt(scanner.nextLine()) - 1;
        if (groupIndex >= 0 && groupIndex < education.groups.size()) {
            return education.groups.get(groupIndex);
        } else {
            System.out.println("Invalid group index!");
            return null;
        }
    }

    private static Student selectStudent(Scanner scanner, Group group) {
        group.printAllStudents();
        System.out.println("Select a student:");
        int studentIndex = Integer.parseInt(scanner.nextLine()) - 1;
        if (studentIndex >= 0 && studentIndex < group.students.size()) {
            return group.students.get(studentIndex);
        } else {
            System.out.println("Invalid student index!");
            return null;
        }
    }
}