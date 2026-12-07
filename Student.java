import java.util.HashMap;
import java.util.Map;
public class Student 
{
    private int id;
    private String name;
    private Map<String, Double> grades;
    public Student(int id, String name) 
    {
        this.id = id;
        this.name = name;
        this.grades = new HashMap<>();
    }
    public int getId() 
    {
        return id;
    }
    public String getName() 
    {
        return name;
    }
    public Map<String, Double> getGrades() 
    {
        return grades;
    }
    public void setName(String name) 
    {
        if (name != null && !name.trim().isEmpty()) 
        {
            this.name = name;
        } 
        else 
        {
            System.out.println("Invalid student name!");
        }
    }
    public void addGrade(String subject, double marks) 
    {
        if (subject == null || subject.trim().isEmpty()) 
        {
            System.out.println("Invalid subject name!");
            return;
        }
        if (marks >= 0 && marks <= 100) 
        {
            grades.put(subject, marks);
            System.out.println("Marks added successfully!");
        } 
        else 
        {
            System.out.println("Invalid marks! Enter marks between 0 and 100.");
        }
    }
    public double calculateAverage() 
    {
        if (grades.isEmpty()) 
        {
            return 0;
        }
        double total = 0;
        for (double marks : grades.values()) 
        {
            total += marks;
        }
        return total / grades.size();
    }
    public double calculateGPA() 
    {
        return calculateAverage() / 10;
    }
    public String calculateGrade() 
    {
        double avg = calculateAverage();
        if (avg >= 90) 
        {
            return "A";
        } 
        else if (avg >= 80) 
        {
            return "B";
        } 
        else if (avg >= 70) 
        {
            return "C";
        } 
        else if (avg >= 60) 
        {
            return "D";
        } 
        else 
        {
            return "Fail";
        }
    }
}


