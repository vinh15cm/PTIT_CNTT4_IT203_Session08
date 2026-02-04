import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> list = new ArrayList<>();

    public static void main(String[] args) {
        int choice;
        do {
            showMenu();
            choice = readInt("Chon chuc nang: ");

            switch (choice) {
                case 1 -> inputStudents();
                case 2 -> displayStudents();
                case 3 -> searchByRank();
                case 4 -> sortByRankDesc();
                case 5 -> System.out.println("Da thoat chuong trinh.");
                default -> System.out.println("Lua chon khong hop le!");
            }
        } while (choice != 5);
    }

    static void showMenu() {
        System.out.println("\n===== QUAN LY DIEM SINH VIEN =====");
        System.out.println("1. Nhap danh sach sinh vien");
        System.out.println("2. Hien thi danh sach sinh vien");
        System.out.println("3. Tim kiem sinh vien theo Hoc luc");
        System.out.println("4. Sap xep theo hoc luc giam dan");
        System.out.println("5. Thoat");
        System.out.println("==================================");
    }

    // 1) Nhập danh sách
    static void inputStudents() {
        int n = readInt("Nhap so luong sinh vien: ");
        for (int i = 1; i <= n; i++) {
            System.out.println("\n-- Sinh vien " + i + " --");

            while (true) {
                try {
                    System.out.print("Ma SV (SVxxx): ");
                    String id = sc.nextLine().trim().toUpperCase();

                    // check trùng id
                    if (existsId(id)) {
                        System.out.println("ID da ton tai, hay nhap ID khac!");
                        continue;
                    }

                    System.out.print("Ho ten: ");
                    String name = sc.nextLine();

                    double score = readDouble("Diem TB (0..10): ");

                    Student s = new Student(id, name, score);
                    list.add(s);
                    break;
                } catch (IllegalArgumentException e) {
                    System.out.println("Loi: " + e.getMessage());
                }
            }
        }
        System.out.println("Nhap danh sach thanh cong!");
    }

    static boolean existsId(String id) {
        for (Student s : list) {
            if (s.getId().equalsIgnoreCase(id)) return true;
        }
        return false;
    }

    // 2) Hiển thị
    static void displayStudents() {
        if (list.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }
        System.out.println("\n--- DANH SACH SINH VIEN ---");
        for (Student s : list) {
            System.out.println(s);
        }
    }

    // 3) Tìm theo học lực
    static void searchByRank() {
        if (list.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }
        System.out.print("Nhap hoc luc can tim (Gioi/Kha/Trung Binh/Yeu): ");
        String key = sc.nextLine().trim().toLowerCase();

        boolean found = false;
        System.out.println("\n--- KET QUA TIM KIEM ---");
        for (Student s : list) {
            if (s.getRank().toLowerCase().equals(key)) {
                System.out.println(s);
                found = true;
            }
        }
        if (!found) System.out.println("Khong co sinh vien nao co hoc luc: " + key);
    }

    // 4) Sắp xếp theo học lực giảm dần
    static void sortByRankDesc() {
        if (list.size() <= 1) {
            System.out.println("Khong can sap xep!");
            return;
        }

        Collections.sort(list, (a, b) -> {
            int cmp = Integer.compare(b.getRankWeight(), a.getRankWeight()); // giảm dần học lực
            if (cmp != 0) return cmp;
            return Double.compare(b.getScore(), a.getScore()); // cùng học lực thì giảm dần điểm
        });

        System.out.println("Da sap xep theo hoc luc giam dan (Gioi > Kha > Trung Binh > Yeu).");
        displayStudents();
    }

    // ===== Hàm nhập an toàn =====
    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so nguyen!");
            }
        }
    }

    static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so hop le!");
            }
        }
    }
}
