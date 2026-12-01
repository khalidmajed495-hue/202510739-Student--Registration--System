
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        loadStudents(students);

        int choice;

        System.out.println("==================================");
        System.out.println("     STUDENT REGISTRATION SYSTEM");
        System.out.println("==================================");

        do {
            System.out.println("\n1. Register Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Calculate Average");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Student Name: ");
                    String name = input.nextLine();

                    System.out.print("Enter Roll Number: ");
                    int roll = input.nextInt();

                    System.out.print("Enter Student Marks: ");
                    double marks = input.nextDouble();
                    input.nextLine();

                    Student s = new Student(name, roll, marks);
                    students.add(s);
                    saveStudents(students);

                    System.out.println("Student registered successfully!");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No students registered.");
                    } else {
                        for (Student student : students) {
                            student.displayInformation();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Roll Number: ");
                    int searchRoll = input.nextInt();
                    boolean found = false;

                    for (Student student : students) {
                        if (student.getStudRollNumber() == searchRoll) {
                            student.displayInformation();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Roll Number: ");
                    int updateRoll = input.nextInt();
                    boolean updated = false;

                    for (Student student : students) {
                        if (student.getStudRollNumber() == updateRoll) {
                            System.out.print("Enter New Marks: ");
                            double newMarks = input.nextDouble();

                            student.setStudMarks(newMarks);
                            saveStudents(students);

                            System.out.println("Marks updated successfully!");
                            updated = true;
                            break;
                        }
                    }

                    if (!updated) {
                        System.out.println("Student not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter Roll Number: ");
                    int deleteRoll = input.nextInt();
                    boolean deleted = false;

                    for (int i = 0; i < students.size(); i++) {
                        if (students.get(i).getStudRollNumber() == deleteRoll) {
                            students.remove(i);
                            saveStudents(students);

                            System.out.println("Student deleted successfully!");
                            deleted = true;
                            break;
                        }
                    }

                    if (!deleted) {
                        System.out.println("Student not found.");
                    }
                    break;

                case 6:
                    if (students.isEmpty()) {
                        System.out.println("No marks available.");
                    } else {
                        double total = 0;

                        for (Student student : students) {
                            total = total + student.getStudMarks();
                        }

                        double average = total / students.size();
                        System.out.println("Average Marks: " + average);
                    }
                    break;

                case 7:
                    System.out.println("Thank you for using");
                    System.out.println("STUDENT REGISTRATION SYSTEM");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 7);

        input.close();
    }

    public static void saveStudents(ArrayList<Student> students) {
        try {
            FileWriter writer = new FileWriter("students.txt");

            for (Student student : students) {
                writer.write(
                    student.getStudName() + "|" +
                    student.getStudRollNumber() + "|" +
                    student.getStudMarks() + "\n"
                );
            }

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving students.");
        }
    }

    public static void loadStudents(ArrayList<Student> students) {
        try {
            BufferedReader reader =
                new BufferedReader(new FileReader("students.txt"));

            String line;

            while ((line = reader.readLine()) != null) {
                String[] data = line.split("\\|");

                String name = data[0];
                int roll = Integer.parseInt(data[1]);
                double marks = Double.parseDouble(data[2]);

                Student s = new Student(name, roll, marks);
                students.add(s);
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("No previous student records found.");
        }
    }
}
