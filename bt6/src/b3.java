import java.util.Scanner;

public class b3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] bienSo = new String[100];
        int n = 0;
        int choice;

        do {
            System.out.println("******************** QUẢN LÝ BIỂN SỐ XE ********************");
            System.out.println("1. Thêm các biển số xe");
            System.out.println("2. Hiển thị danh sách biển số xe");
            System.out.println("3. Tìm kiếm biển số xe");
            System.out.println("4. Tìm biển số xe theo mã tỉnh");
            System.out.println("5. Sắp xếp biển số xe tăng dần");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Nhập số lượng biển số xe: ");
                    n = Integer.parseInt(sc.nextLine());

                    for (int i = 0; i < n; i++) {
                        System.out.print("Nhập biển số xe " + (i + 1) + ": ");
                        bienSo[i] = sc.nextLine();
                    }
                    break;

                case 2:
                    for (int i = 0; i < n; i++) {
                        System.out.println(bienSo[i]);
                    }
                    break;

                case 3:
                    System.out.print("Nhập biển số xe cần tìm: ");
                    String search = sc.nextLine();
                    boolean found = false;

                    for (int i = 0; i < n; i++) {
                        if (bienSo[i].equalsIgnoreCase(search)) {
                            System.out.println("Tìm thấy biển số xe: " + bienSo[i]);
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Không tìm thấy biển số xe");
                    }
                    break;

                case 4:
                    System.out.print("Nhập mã tỉnh cần tìm: ");
                    String maTinh = sc.nextLine();
                    boolean foundProvince = false;

                    for (int i = 0; i < n; i++) {
                        if (bienSo[i].startsWith(maTinh)) {
                            System.out.println(bienSo[i]);
                            foundProvince = true;
                        }
                    }

                    if (!foundProvince) {
                        System.out.println("Không tìm thấy biển số xe theo mã tỉnh");
                    }
                    break;

                case 5:
                    for (int i = 0; i < n - 1; i++) {
                        for (int j = 0; j < n - i - 1; j++) {
                            if (bienSo[j].compareToIgnoreCase(bienSo[j + 1]) > 0) {
                                String temp = bienSo[j];
                                bienSo[j] = bienSo[j + 1];
                                bienSo[j + 1] = temp;
                            }
                        }
                    }
                    System.out.println("Đã sắp xếp biển số xe tăng dần");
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