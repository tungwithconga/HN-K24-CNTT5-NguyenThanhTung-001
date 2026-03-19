package ra.entity;
import java.util.Scanner;

public class Student {
    private String studentId;
    private String studentName;
    private int age;
    private double gpa;

    public Student(String studentId, String studentName, int age, double gpa) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.age = age;
        this.gpa = gpa;
    }

    public Student() {
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }



    public void inputData(Scanner scanner) {
        System.out.print("Nhập mã SV: ");
        this.studentId = scanner.nextLine();

        System.out.print("Nhập tên SV: ");
        this.studentName = scanner.nextLine();

        while (true) {
            try {
                System.out.print("Nhập tuổi (>=18): ");
                this.age = Integer.parseInt(scanner.nextLine());
                if (age >= 18) break;
                System.out.println("Tuổi phải >= 18!");
            } catch (Exception e) {
                System.out.println("Nhập sai định dạng!");
            }
        }

        while (true) {
            try {
                System.out.print("Nhập GPA (0-10): ");
                this.gpa = Double.parseDouble(scanner.nextLine());
                if (gpa >= 0 && gpa <= 10) break;
                System.out.println("GPA phải từ 0-10!");
            } catch (Exception e) {
                System.out.println("Nhập sai định dạng!");
            }
        }
    }
    public void displayData() {
        System.out.printf("%-10s %-20s %-5d %-5.2f\n", studentId, studentName, age, gpa);
    }
}