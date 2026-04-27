import java.util.Scanner;

public class bt1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] diem = new double[100];
        int n = 0;
        int choice;

        do {
            System.out.println("********** QUẢN LÝ ĐIỂM SINH VIÊN **********");
            System.out.println("1. Nhập điểm sinh viên");
            System.out.println("2. Hiển thị danh sách điểm");
            System.out.println("3. Tìm điểm cao nhất");
            System.out.println("4. Tìm kiếm điểm");
            System.out.println("5. Sắp xếp điểm tăng dần");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Nhập số lượng sinh viên: ");
                    n = sc.nextInt();

                    for (int i = 0; i < n; i++) {
                        do {
                            System.out.print("Nhập điểm sinh viên " + (i + 1) + ": ");
                            diem[i] = sc.nextDouble();
                        } while (diem[i] < 0 || diem[i] > 10);
                    }
                    break;

                case 2:
                    for (int i = 0; i < n; i++) {
                        System.out.println("Sinh viên " + (i + 1) + ": " + diem[i]);
                    }
                    break;

                case 3:
                    double max = diem[0];
                    for (int i = 1; i < n; i++) {
                        if (diem[i] > max) {
                            max = diem[i];
                        }
                    }
                    System.out.println("Điểm cao nhất: " + max);
                    break;

                case 4:
                    System.out.print("Nhập điểm cần tìm: ");
                    double x = sc.nextDouble();
                    boolean found = false;

                    for (int i = 0; i < n; i++) {
                        if (diem[i] == x) {
                            System.out.println("Tìm thấy tại vị trí: " + i);
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Không tìm thấy điểm");
                    }
                    break;

                case 5:
                    for (int i = 0; i < n - 1; i++) {
                        for (int j = 0; j < n - i - 1; j++) {
                            if (diem[j] > diem[j + 1]) {
                                double temp = diem[j];
                                diem[j] = diem[j + 1];
                                diem[j + 1] = temp;
                            }
                        }
                    }
                    System.out.println("Đã sắp xếp tăng dần");
                    break;

                case 6:
                    System.out.println("Thoát chương trình");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }
        } while (choice != 6);
    }
}