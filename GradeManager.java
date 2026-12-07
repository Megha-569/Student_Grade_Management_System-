import java.util.*;
public class GradeManager 
{
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) 
    {
        int choice;
        do 
        {
            System.out.println("\n===== STUDENT GRADE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Display Class Statistics");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) 
            {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    displayStatistics();
                    break;
                case 5:
                    System.out.println("Thank you for using the system!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
        while (choice != 5);
        sc.close();
    }
    static void addStudent() 
    {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        for (Student s : students) 
        {
            if (s.getId() == id) 
            {
                System.out.println("Student ID already exists!");
                return;
            }
        }
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        Student student = new Student(id, name);
        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 1; i <= n; i++) 
        {
            System.out.print("Enter subject name: ");
            String subject = sc.nextLine();
            System.out.print("Enter marks: ");
            double marks = sc.nextDouble();
            sc.nextLine();
            student.addGrade(subject, marks);
        }
        students.add(student);
        System.out.println("Student added successfully!");
    }
    static void viewStudents() 
    {
        if (students.isEmpty()) 
        {
            System.out.println("No students available!");
            return;
        }
        for (Student s : students) 
        {
            System.out.println("\nStudent ID: " + s.getId());
            System.out.println("Name: " + s.getName());

            System.out.println("Average: " +
                    s.calculateAverage());

            System.out.println("GPA: " +
                    s.calculateAverage() / 10);

        }
    }
    static void searchStudent() 
    {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        for (Student s : students) 
        {
            if (s.getId() == id) 
            {
                System.out.println("Student Found!");
                System.out.println("Name: " + s.getName());
                System.out.println("Average: " + s.calculateAverage());
                return;
            }
        }
        System.out.println("Student not found!");
    }
    static void displayStatistics() 
    {
        if (students.isEmpty()) 
        {
            System.out.println("No student records available!");
            return;
        }
        double total = 0;
        double highest = -1;
        double lowest = 101;
        String topper = "";
        String lowestStudent = "";
        ArrayList<Double> averages = new ArrayList<>();
        for (Student s : students) 
        {
            double avg = s.calculateAverage();
            total += avg;
            averages.add(avg);
            if (avg > highest) 
            {
                highest = avg;
                topper = s.getName();
            }
            if (avg < lowest) 
            {
                lowest = avg;
                lowestStudent = s.getName();
            }
        }
        Collections.sort(averages);
        int size = averages.size();
        double median;
        if (size % 2 == 0) 
        {
            median = (averages.get(size / 2 - 1) + averages.get(size / 2)) / 2;
        } 
        else 
        {
            median = averages.get(size / 2);
        }
        System.out.println("\n===== CLASS STATISTICS =====");
        System.out.println("Class Average: " + total / size);
        System.out.println("Highest Average: " + highest);
        System.out.println("Topper: " + topper);
        System.out.println("Lowest Average: " + lowest);
        System.out.println("Lowest Student: " + lowestStudent);
        System.out.println("Median: " + median);
    }
}


