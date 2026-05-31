package core;

/**
 * A simple, basic class that provides comparative text between Arrays and ArrayLists.
 * Written using standard String return methods so it is extremely easy to explain in a college viva!
 */
public class Arralist {

    // 1. Difference between Array and ArrayList
    public static String getArrayVsArrayListDiff() {
        return "1. ARRAY vs ARRAYLIST COMPARISON\n"
             + "========================================================\n\n"
             + "* Size Difference:\n"
             + "  - Array: Fixed (static) size. Once created (e.g. Student[100]), its size cannot change.\n"
             + "  - ArrayList: Dynamic size. It grows automatically when elements are added.\n\n"
             + "* Insertion & Deletion:\n"
             + "  - Array: Requires manual code to find free index or shift subsequent items left on deletion.\n"
             + "  - ArrayList: Very easy using built-in list.add() and list.remove() methods.\n\n"
             + "* Memory Overhead:\n"
             + "  - Array: Continuously allocated in memory, no extra overhead.\n"
             + "  - ArrayList: Uses slightly more memory because it wraps around a standard array and handles resizing internally.";
    }

    // 2. Why ArrayList was chosen for this project
    public static String getWhyArrayListChosen() {
        return "2. WHY ARRAYLIST WAS CHOSEN FOR THIS PROJECT\n"
             + "========================================================\n\n"
             + "* Automatic Resizing:\n"
             + "  - Since we don't know how many students will be registered, using a dynamic ArrayList prevents the program from throwing IndexOutOfBounds exceptions when the roster expands.\n\n"
             + "* Simpler Code (CRUD):\n"
             + "  - ArrayList provides built-in methods like add(), remove(), size(), and get() which makes writing Add, Update, and Delete operations extremely clean and easy to explain.\n\n"
             + "* Dynamic Search:\n"
             + "  - We can easily loop through the ArrayList using basic for-each loops to perform search operations in real-time.";
    }

    // 3. Data Structures used in this project
    public static String getDataStructuresUsed() {
        return "3. DATA STRUCTURES USED IN THIS PROJECT\n"
             + "========================================================\n\n"
             + "* ArrayList<Student> (in StudentManager.java):\n"
             + "  - This is the main dynamic database that stores all active student records in memory.\n\n"
             + "* List<user> (in userservice.java):\n"
             + "  - An ArrayList used to store registered admin credentials for portal login validation.\n\n"
             + "* Object[][] (in JTable):\n"
             + "  - A standard 2D Array used as a visual buffer to cache and display student data inside the Swing table.";
    }
}
