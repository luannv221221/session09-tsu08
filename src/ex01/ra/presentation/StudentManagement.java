package ex01.ra.presentation;

import ex01.ra.entity.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentManagement {
    //khai bao danh sach sinh vien
    private static List<Student> students = new ArrayList<>();
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("*********************QUẢN LÝ SINH VIÊN********************");
            System.out.println("1. Hiển thị danh sách sinh viên");
            System.out.println("2. Thêm sinh viên");
            System.out.println("3. Cập nhật thông tin sinh viên theo mã sinh viên");
            System.out.println("4. Xóa sinh viên theo mã sinh viên");
            System.out.println("5. Tìm sinh viên theo tên sinh viên");
            System.out.println("6. Thoát");
            System.out.println("Moi ban chon tu 1 - 6");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    displayListStudent();
                    break;
                case 2:
                    createStudent(sc);
                    break;
                case 3:
                    updateStudent(sc);
                    break;
                case 4:
                    deleteStudent(sc);
                    break;
                case 5:
                    break;
                case 6:
                    System.exit(0);
            }
        }while (true);

    }

    // phuong thuc hien thi danh sach sinh vien
    public static void displayListStudent(){
        System.out.println("Danh sach sinh vien ");
        for (Student student : students) {
            student.displayData();
        }
    }
    // phuong thuc hien them moi sinh vien
    public static void createStudent(Scanner sc){
        Student student = new Student();
        student.inputData(sc);
        students.add(student);
    }
    // phuong thuc kiem tra xem ma co ton tai hay khong neu co tra ve doi tuong sinh vien theo ma neu khong tra ve null (ghi chus cho hieu thoi)

    /**
     * check student exits in the list student by their studentCode
     * @param studentId
     * @return the student object7 if a match return null no student exits with the given studentId
     */

    public static Student findStudentByStudentCode(String studentId){
        for (Student student : students) {
            if(studentId.equals(student.getStudentId())){
                return student;
            }
        }
        return null;
    }

    public static void updateStudent(Scanner sc){
        System.out.println("Nhap vao ma sinh vien can sua");
        String studentId = sc.nextLine();
        Student student = findStudentByStudentCode(studentId);
        if(student != null){
            System.out.println("Nhap vao ten : ");
            student.setStudentName(sc.nextLine());
            System.out.println("Nhap vao tuoi ");
            student.setAge(Integer.parseInt(sc.nextLine()));
            System.out.println("Nhap vao chuyen nganh");
            student.setMajor(sc.nextLine());
        } else {
            System.err.println("Khong co sinh vien nao khop vowi ma "+studentId);
        }
    }

    public static void deleteStudent(Scanner sc){
        System.out.println("Nhap vao ma sinh vien can xoa");
        String studentId = sc.nextLine();
        Student student = findStudentByStudentCode(studentId);
        if(student != null){
            students.remove(student);
            System.out.println("Xoa thanh cong !!! ");
        } else {
            System.err.println("Khong tim thay ma can xoa "+studentId);
        }
    }
}
