import java.io.*;
import java.util.HashMap;
import java.util.Scanner;

class Student implements Serializable {

    private static final long serialVersionUID = 1L;

    private final int rollNo;
    private String name;
    private String branch;

    public Student(int rollNo, String name, String branch) {
        this.rollNo = rollNo;
        this.name = name;
        this.branch = branch;
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public String getBranch() {
        return branch;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public void displayStudent() {
        System.out.println("Roll No : " + rollNo);
        System.out.println("Name    : " + name);
        System.out.println("Branch  : " + branch);
        System.out.println("----------------------------");
    }
}

public class StudentManagementSystem {

    static HashMap<Integer, Student> studentMap = new HashMap<>();
    static final String FILE_NAME = "students.dat";

    public static void main(String[] args) {

        loadFromFile();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent(sc);
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent(sc);
                    break;

                case 4:
                    updateStudent(sc);
                    break;

                case 5:
                    deleteStudent(sc);
                    break;

                case 6:
                    saveToFile();
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    // ================= ADD =================
    static void addStudent(Scanner sc) {

        System.out.print("Enter Roll No: ");
        int rollNo = sc.nextInt();
        sc.nextLine();

        if (studentMap.containsKey(rollNo)) {
            System.out.println("Error: Roll Number already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Branch: ");
        String branch = sc.nextLine();

        Student student = new Student(rollNo, name, branch);
        studentMap.put(rollNo, student);

        saveToFile();
        System.out.println("Student Added Successfully!");
    }

    // ================= VIEW =================
    static void viewStudents() {

        if (studentMap.isEmpty()) {
            System.out.println("No Students Found!");
            return;
        }

        for (Student s : studentMap.values()) {
            s.displayStudent();
        }
    }

    // ================= SEARCH =================
    static void searchStudent(Scanner sc) {

        System.out.print("Enter Roll No to Search: ");
        int rollNo = sc.nextInt();

        Student student = studentMap.get(rollNo);

        if (student != null) {
            student.displayStudent();
        } else {
            System.out.println("Student Not Found!");
        }
    }

    // ================= UPDATE =================
    static void updateStudent(Scanner sc) {

        System.out.print("Enter Roll No to Update: ");
        int rollNo = sc.nextInt();
        sc.nextLine();

        Student student = studentMap.get(rollNo);

        if (student != null) {

            System.out.print("Enter New Name: ");
            student.setName(sc.nextLine());

            System.out.print("Enter New Branch: ");
            student.setBranch(sc.nextLine());

            saveToFile();
            System.out.println("Student Updated Successfully!");

        } else {
            System.out.println("Student Not Found!");
        }
    }

    // ================= DELETE =================
    static void deleteStudent(Scanner sc) {

        System.out.print("Enter Roll No to Delete: ");
        int rollNo = sc.nextInt();

        if (studentMap.remove(rollNo) != null) {
            saveToFile();
            System.out.println("Student Deleted Successfully!");
        } else {
            System.out.println("Student Not Found!");
        }
    }

    // ================= SAVE =================
    static void saveToFile() {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(studentMap);
        } catch (IOException e) {
            System.out.println("Error Saving Data!");
        }
    }

    // ================= LOAD =================
    @SuppressWarnings("unchecked")
    static void loadFromFile() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            studentMap = (HashMap<Integer, Student>) ois.readObject();
        } catch (Exception e) {
            studentMap = new HashMap<>();
        }
    }
}