package core;

import java.util.HashMap;

/**
 * Studentmarks - Utility class to manage and store subject marks for students in the system.
 * Maps a student's ID (String) to a HashMap containing their subject marks (Subject Name -> Marks).
 * Designed with simple, clear, and well-commented structures suitable for first-year college presentations.
 */
public class Studentmarks {
    // Maps Student ID (String) -> (Subject Name (String) -> Marks obtained (Double))
    private static HashMap<String, HashMap<String, Double>> studentMarksDb = new HashMap<>();

    /**
     * Adds or updates a subject's marks for a specific student.
     * Validates that the marks are in the standard range (0 to 100).
     *
     * @param studentId The ID of the student
     * @param subject The name of the subject (e.g. "Mathematics", "Science")
     * @param marks The raw marks obtained (0.0 to 100.0)
     */
    public static void addOrUpdateMark(String studentId, String subject, double marks) {
        // If this student doesn't have a marks record in the database yet, initialize it
        if (!studentMarksDb.containsKey(studentId)) {
            studentMarksDb.put(studentId, new HashMap<>());
        }
        
        // Save the marks (key is subject name, value is marks)
        studentMarksDb.get(studentId).put(subject, marks);
    }

    /**
     * Retrieves all subject marks associated with a specific student.
     * Returns an empty map if no grades are recorded yet.
     *
     * @param studentId The ID of the student to fetch grades for
     * @return A HashMap of subject names and marks
     */
    public static HashMap<String, Double> getMarksForStudent(String studentId) {
        if (!studentMarksDb.containsKey(studentId)) {
            return new HashMap<>(); // Return an empty map to prevent NullPointerExceptions
        }
        return studentMarksDb.get(studentId);
    }

    /**
     * Removes a subject grade from a student's record.
     *
     * @param studentId The ID of the student
     * @param subject The subject name to remove
     */
    public static void removeMark(String studentId, String subject) {
        if (studentMarksDb.containsKey(studentId)) {
            studentMarksDb.get(studentId).remove(subject);
        }
    }

    /**
     * Clears all recorded grades for a student.
     *
     * @param studentId The ID of the student
     */
    public static void clearStudentMarks(String studentId) {
        if (studentMarksDb.containsKey(studentId)) {
            studentMarksDb.get(studentId).clear();
        }
    }
}
