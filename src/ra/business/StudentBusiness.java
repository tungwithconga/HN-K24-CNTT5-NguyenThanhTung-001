package ra.business;

import ra.entity.Student;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class StudentBusiness {
    private static StudentBusiness instance;
    private List<Student> studentList;

    private StudentBusiness() {
        studentList = new ArrayList<>();
    }

    public static StudentBusiness getInstance() {
        if (instance == null) {
            instance = new StudentBusiness();
        }
        return instance;
    }

    // hiển thị
    public void displayList() {
        if (studentList.isEmpty()) {
            System.out.println("Danh sách rỗng!");
            return;
        }
        System.out.printf("%-10s %-20s %-5s %-5s\n", "ID", "Name", "Age", "GPA");
        studentList.forEach(Student::displayData);
    }

    // thêm
    public void addStudent(Student student) {
        boolean exists = studentList.stream()
                .anyMatch(s -> s.getStudentId().equals(student.getStudentId()));

        if (exists) {
            System.out.println("Mã SV đã tồn tại!");
        } else {
            studentList.add(student);
            System.out.println("Thêm thành công!");
        }
    }

    // cập nhật
    public void updateStudent(String id, Scanner scanner) {
        Optional<Student> opt = studentList.stream()
                .filter(s -> s.getStudentId().equals(id))
                .findFirst();

        if (opt.isPresent()) {
            Student s = opt.get();

            System.out.println("1. Sửa tên");
            System.out.println("2. Sửa tuổi");
            System.out.println("3. Sửa GPA");

            try {
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        System.out.print("Tên mới: ");
                        s.setStudentName(scanner.nextLine());
                        break;
                    case 2:
                        System.out.print("Tuổi mới: ");
                        s.setAge(Integer.parseInt(scanner.nextLine()));
                        break;
                    case 3:
                        System.out.print("GPA mới: ");
                        s.setGpa(Double.parseDouble(scanner.nextLine()));
                        break;
                    default:
                        System.out.println("Không hợp lệ");
                }
            } catch (Exception e) {
                System.out.println("Nhập sai!");
            }
        } else {
            System.out.println("Không tìm thấy sinh viên!");
        }
    }

    // xóa
    public void deleteStudent(String id) {
        boolean removed = studentList.removeIf(s -> s.getStudentId().equals(id));
        if (!removed) {
            System.out.println("Không tồn tại sinh viên!");
        } else {
            System.out.println("Xóa thành công!");
        }
    }

}
