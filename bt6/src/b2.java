import java.util.Scanner;

public class b2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name = "";
        String email = "";
        String phone = "";
        String password = "";

        int choice;

        do {
            System.out.println("******************** QUẢN LÝ NGƯỜI DÙNG ********************");
            System.out.println("1. Nhập thông tin người dùng");
            System.out.println("2. Chuẩn hóa họ tên");
            System.out.println("3. Kiểm tra email hợp lệ");
            System.out.println("4. Kiểm tra số điện thoại hợp lệ");
            System.out.println("5. Kiểm tra mật khẩu hợp lệ");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Nhập họ tên: ");
                    name = sc.nextLine();

                    System.out.print("Nhập email: ");
                    email = sc.nextLine();

                    System.out.print("Nhập số điện thoại: ");
                    phone = sc.nextLine();

                    System.out.print("Nhập mật khẩu: ");
                    password = sc.nextLine();
                    break;

                case 2:
                    name = name.trim().toLowerCase();
                    String[] words = name.split("\\s+");
                    StringBuilder result = new StringBuilder();

                    for (String word : words) {
                        result.append(Character.toUpperCase(word.charAt(0)))
                                .append(word.substring(1))
                                .append(" ");
                    }

                    name = result.toString().trim();
                    System.out.println("Họ tên sau chuẩn hóa: " + name);
                    break;

                case 3:
                    String emailRegex = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,6}$";
                    System.out.println(email.matches(emailRegex) ? "Email hợp lệ" : "Email không hợp lệ");
                    break;

                case 4:
                    String phoneRegex = "^(03|05|07|08|09)\\d{8}$";
                    System.out.println(phone.matches(phoneRegex) ? "Số điện thoại hợp lệ" : "Số điện thoại không hợp lệ");
                    break;

                case 5:
                    String passRegex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$!%]).{8,}$";
                    System.out.println(password.matches(passRegex) ? "Mật khẩu hợp lệ" : "Mật khẩu không hợp lệ");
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