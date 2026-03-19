package ra.presentation;
import ra.business.StudentBusiness;
import ra.entity.Student;

import java.util.Scanner;

public class StudentManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentBusiness business = StudentBusiness.getInstance();

        while (true) {
            System.out.println("\n******************* QUẢN LÝ SINH VIÊN **********************");
            System.out.println("1. Hiển thị danh sách toàn bộ sinh viên");
            System.out.println("2. Thêm mới sinh viên");
            System.out.println("3. Cập nhật thông tin theo mã sinh viên");
            System.out.println("4. Xóa sinh viên");
            System.out.println("5. Tìm kiếm sinh viên theo tên");
            System.out.println("6. Lọc danh sách sinh viên Giỏi");
            System.out.println("7. Sắp xếp danh sách sinh viên giảm dần theo điểm");
            System.out.println("8. Thoát");

            try {
                System.out.print("Chọn: ");
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1:
                        business.displayList();
                        break;

                    case 2:
                            Student s = new Student();
                            s.inputData(scanner);
                            business.addStudent(s);
                            break;

                    case 3:
                        System.out.print("Nhập ID: ");
                        business.updateStudent(scanner.nextLine(), scanner);
                        break;

                    case 4:
                        System.out.print("Nhập ID: ");
                        business.deleteStudent(scanner.nextLine());
                        break;
                    case 5:
                        break;
                    case 6:
                        break;
                    case 7:
                        break;
                    case 8:
                        System.exit(0);

                    default:
                        System.out.println("Vui lòng nhập hợp lệ");
                }

            } catch (Exception e) {
                System.out.println("Lỗi nhập dữ liệu!");
            }
        }
    }
}