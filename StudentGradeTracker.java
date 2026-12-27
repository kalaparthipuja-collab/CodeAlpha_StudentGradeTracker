
import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> names = new ArrayList<>();
        ArrayList<Integer> marks = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Calculate Average");
            System.out.println("4. Find Highest Marks");
            System.out.println("5. Find Lowest Marks");
            System.out.println("6. Complete Summary Report");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter marks: ");
                    int mark = sc.nextInt();
                    sc.nextLine();

                    if (mark < 0 || mark > 100) {
                        System.out.println("Invalid marks! Enter 0 to 100.");
                    } else {
                        names.add(name);
                        marks.add(mark);
                        System.out.println("Student added successfully!");
                    }
                    break;

                case 2:
                    if (names.isEmpty()) {
                        System.out.println("No students available.");
                    } else {
                        for (int i = 0; i < names.size(); i++) {
                            System.out.println(
                                names.get(i) + " : " + marks.get(i)
                            );
                        }
                    }
                    break;

                case 3:
                    if (marks.isEmpty()) {
                        System.out.println("No marks available.");
                    } else {
                        int total = 0;

                        for (int m : marks) {
                            total += m;
                        }

                        double average = (double) total / marks.size();

                        System.out.println("Average: " + average);
                    }
                    break;

                case 4:
                    if (marks.isEmpty()) {
                        System.out.println("No students available.");
                    } else {
                        int highest = marks.get(0);

                        for (int m : marks) {
                            if (m > highest) {
                                highest = m;
                            }
                        }

                        System.out.println("Highest Marks: " + highest);
                    }
                    break;

                case 5:
                    if (marks.isEmpty()) {
                        System.out.println("No students available.");
                    } else {
                        int lowest = marks.get(0);

                        for (int m : marks) {
                            if (m < lowest) {
                                lowest = m;
                            }
                        }

                        System.out.println("Lowest Marks: " + lowest);
                    }
                    break;

                case 6:
                    if (names.isEmpty()) {
                        System.out.println("No students available.");
                    } else {

                        int total = 0;
                        int highest = marks.get(0);
                        int lowest = marks.get(0);

                        String highName = names.get(0);
                        String lowName = names.get(0);

                        System.out.println("\n===== SUMMARY REPORT =====");

                        for (int i = 0; i < names.size(); i++) {

                            int m = marks.get(i);
                            total += m;

                            String grade;

                            if (m >= 90) {
                                grade = "A";
                            } else if (m >= 75) {
                                grade = "B";
                            } else if (m >= 60) {
                                grade = "C";
                            } else if (m >= 40) {
                                grade = "D";
                            } else {
                                grade = "Fail";
                            }

                            System.out.println(
                                names.get(i) + " | " + m +
                                " | Grade: " + grade
                            );

                            if (m > highest) {
                                highest = m;
                                highName = names.get(i);
                            }

                            if (m < lowest) {
                                lowest = m;
                                lowName = names.get(i);
                            }
                        }

                        double average = (double) total / marks.size();

                        System.out.println("--------------------------");
                        System.out.println("Total Marks: " + total);
                        System.out.println("Average: " + average);
                        System.out.println("Highest: " + highName + " - " + highest);
                        System.out.println("Lowest: " + lowName + " - " + lowest);
                    }
                    break;

                case 7:
                    System.out.println("Thank you! Project closed.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}
