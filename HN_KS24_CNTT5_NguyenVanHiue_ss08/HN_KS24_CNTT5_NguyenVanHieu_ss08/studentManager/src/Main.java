import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static Student[] students;
    static int n = 0;

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("===== QUAN LY DIEM SINH VIEN =====");
            System.out.println("1. Nhap danh sach sinh vien");
            System.out.println("2. Hien thi danh sach sinh vien");
            System.out.println("3. Tim kiem sinh vien theo hoc luc");
            System.out.println("4. Sap xep theo hoc luc giam dan");
            System.out.println("5. Thoat");
            System.out.println("==================================");
            System.out.print("Chon chuc nang: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    inputStudents();
                    break;
                case 2:
                    showStudents();
                    break;
                case 3:
                    searchByRank();
                    break;
                case 4:
                    sortByScoreDesc();
                    break;
                case 5:
                    System.out.println("Thoat chuong trinh!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        } while (choice != 5);
    }

    // Chức năng 1: Nhập danh sách
    static void inputStudents() {
        System.out.print("Nhap so luong sinh vien: ");
        n = Integer.parseInt(sc.nextLine());

        students = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Nhap sinh vien thu " + (i + 1));

            String id;
            do {
                System.out.print("Ma SV: ");
                id = sc.nextLine();
            } while (!id.startsWith("SV") || id.length() != 5);

            System.out.print("Ho ten: ");
            String name = sc.nextLine();

            System.out.print("Diem trung binh: ");
            double score = Double.parseDouble(sc.nextLine());

            students[i] = new Student(id, name, score);
        }
    }

    // Chức năng 2: Hiển thị
    static void showStudents() {
        if (students == null) {
            System.out.println("Chua co danh sach sinh vien!");
            return;
        }

        for (Student s : students) {
            System.out.println(s);
        }
    }

    // Chức năng 3: Tìm theo học lực
    static void searchByRank() {
        if (students == null) {
            System.out.println("Chua co danh sach sinh vien!");
            return;
        }

        System.out.print("Nhap hoc luc can tim: ");
        String rank = sc.nextLine();

        boolean found = false;
        for (Student s : students) {
            if (s.getRank().equalsIgnoreCase(rank)) {
                System.out.println(s);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Khong tim thay sinh vien phu hop!");
        }
    }

    // Chức năng 4: Sắp xếp giảm dần theo điểm
    static void sortByScoreDesc() {
        if (students == null) {
            System.out.println("Chua co danh sach sinh vien!");
            return;
        }

        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (students[i].getScore() < students[j].getScore()) {
                    Student temp = students[i];
                    students[i] = students[j];
                    students[j] = temp;
                }
            }
        }

        System.out.println("Da sap xep xong!");
    }
}
