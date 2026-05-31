package core;

/**
 * The Student class represents a single student record based on the project report specifications.
 * Attributes: Student ID, Name, Age, Course, Attendance, and Marks.
 * Designed to be simple, standard, and easy to explain for a first-year student.
 */
public class Student {
    private String studentId;
    private String name;
    private int age;
    private String course;
    private int year;
    private double attendance; // Attendance percentage (e.g., 85.5)
    private double cgpa;       // Cumulative Grade Point Average (e.g., 9.15 out of 10.0)

    // Constructor to initialize a student record
    public Student(String studentId, String name, int age, String course, int year, double attendance, double cgpa) {
        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.course = course;
        this.year = year;
        this.attendance = attendance;
        this.cgpa = cgpa;
    }

    // --- GETTERS AND SETTERS ---
    // Standard accessors and mutators for all fields

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public double getAttendance() {
        return attendance;
    }

    public void setAttendance(double attendance) {
        this.attendance = attendance;
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }
}
