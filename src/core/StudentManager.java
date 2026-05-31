package core;

import java.util.ArrayList;

/**
 * Manager class that acts as an in-memory database of student records.
 * Uses simple for-loops and standard ArrayList methods, making it extremely
 * easy to explain in a first-year college viva.
 */
public class StudentManager {
    // Dynamic list holding all Student objects
    private ArrayList<Student> studentList;

    // Constructor - Initializes the list and prepopulates mock data
    public StudentManager() {
        this.studentList = new ArrayList<>();
        this.loadSampleData();
    }

    /**
     * Adds a new student record to the system.
     * Checks for duplicates beforehand to maintain ID uniqueness.
     * @param student The new Student object to add.
     * @return true if added successfully, false if ID already exists.
     */
    public boolean addStudent(Student student) {
        // 1. Loop through all students to check if the ID already exists
        for (int i = 0; i < studentList.size(); i++) {
            Student s = studentList.get(i);
            if (s.getStudentId().equalsIgnoreCase(student.getStudentId())) {
                // Duplicate ID found! Return false (add failed)
                return false;
            }
        }
        
        // 2. No duplicates found, add to list and return true
        studentList.add(student);
        return true;
    }

    /**
     * Removes a student record by ID.
     * @param studentId The ID of the student to remove.
     * @return true if successfully found and deleted, false otherwise.
     */
    public boolean deleteStudent(String studentId) {
        // Loop through the list to find the student with the matching ID
        for (int i = 0; i < studentList.size(); i++) {
            Student s = studentList.get(i);
            if (s.getStudentId().equalsIgnoreCase(studentId)) {
                // Found! Remove from list and return true
                studentList.remove(i);
                return true;
            }
        }
        // Student not found
        return false;
    }

    /**
     * Updates an existing student record with new details.
     * @param studentId The primary key ID to identify which student to edit.
     * @param student A Student object containing the updated fields.
     * @return true if successfully updated, false if record not found.
     */
    public boolean updateStudent(String studentId, Student student) {
        // Search for the matching student record in the database
        for (int i = 0; i < studentList.size(); i++) {
            Student s = studentList.get(i);
            if (s.getStudentId().equalsIgnoreCase(studentId)) {
                // Apply update fields
                s.setName(student.getName());
                s.setAge(student.getAge());
                s.setCourse(student.getCourse());
                s.setYear(student.getYear());
                s.setAttendance(student.getAttendance());
                s.setCgpa(student.getCgpa());
                return true;
            }
        }
        return false;
    }

    /**
     * Searches for students by matching ID or name.
     * If query is blank/empty, returns a copy of all students.
     * @param query The search text.
     * @return ArrayList of matching Student records.
     */
    public ArrayList<Student> searchStudent(String query) {
        // 1. If query is blank, return a new list containing all current records
        if (query == null || query.trim().isEmpty()) {
            return new ArrayList<>(this.studentList);
        }

        // 2. Otherwise, perform a search match
        ArrayList<Student> result = new ArrayList<>();
        String lowerQuery = query.toLowerCase().trim();

        for (int i = 0; i < studentList.size(); i++) {
            Student s = studentList.get(i);
            
            // Check if ID contains query OR name contains query
            boolean idMatches = s.getStudentId().toLowerCase().contains(lowerQuery);
            boolean nameMatches = s.getName().toLowerCase().contains(lowerQuery);
            
            if (idMatches || nameMatches) {
                result.add(s);
            }
        }

        return result;
    }

    /**
     * Gets the full list of students.
     */
    public ArrayList<Student> getAllStudents() {
        return this.studentList;
    }

    /**
     * Seeds the system with initial sample data to make the UI populated on startup.
     */
    private void loadSampleData() {
        this.studentList.add(new Student("1001", "Alex Mercer", 19, "Computer Science", 1, 92.5, 9.1));
        this.studentList.add(new Student("1002", "Sophia Carter", 18, "Computer Science", 2, 88.0, 8.55));
        this.studentList.add(new Student("1003", "Marcus Vance", 20, "Electrical Engineering", 3, 78.4, 7.2));
        this.studentList.add(new Student("1004", "Emily Watson", 19, "Mechanical Engineering", 4, 95.0, 9.4));
        this.studentList.add(new Student("1005", "Daniel Kim", 18, "Computer Science", 1, 64.2, 6.8));
        this.studentList.add(new Student("1006", "Olivia Martinez", 19, "Civil Engineering", 2, 82.1, 7.95));
    }
}
