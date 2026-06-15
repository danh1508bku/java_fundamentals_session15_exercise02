import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SubjectManager<Subject> manager = new SubjectManager<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== CHƯƠNG TRÌNH QUẢN LÝ MÔN HỌC =====");
            System.out.println("1. Hiển thị danh sách môn học");
            System.out.println("2. Thêm môn học");
            System.out.println("3. Xóa môn học");
            System.out.println("4. Tìm kiếm môn học theo tên");
            System.out.println("5. Lọc môn học theo tín chỉ (> 3)");
            System.out.println("6. Thoát");
            System.out.print("Mời bạn chọn chức năng (1-6): ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập vào một số nguyên từ 1 đến 6!");
                continue;
            }

            switch (choice) {
                case 1:
                    manager.displaySubjects();
                    break;

                case 2:
                    System.out.println("--- Nhập thông tin môn học mới ---");
                    System.out.print("Nhập mã môn học (code): ");
                    String code = scanner.nextLine();

                    System.out.print("Nhập tên môn học (name): ");
                    String name = scanner.nextLine();

                    int credits = 0;
                    // Vòng lặp kết hợp try-catch và throw để yêu cầu nhập lại nếu sai số tín chỉ
                    while (true) {
                        try {
                            System.out.print("Nhập số tín chỉ (credits): ");
                            credits = Integer.parseInt(scanner.nextLine());

                            // Kiểm tra điều kiện ngoại lệ nghiệp vụ (yêu cầu từ đề bài: âm hoặc > 10)
                            if (credits < 0 || credits > 10) {
                                throw new IllegalArgumentException("Số tín chỉ không hợp lệ! Phải từ 0 đến 10.");
                            }
                            break; // Nhập đúng thì thoát vòng lặp nhập tín chỉ
                        } catch (NumberFormatException e) {
                            System.out.println("Lỗi: Tín chỉ phải là một chữ số nguyên hợp lệ!");
                        } catch (IllegalArgumentException e) {
                            System.out.println("Lỗi ngoại lệ: " + e.getMessage());
                        }
                        System.out.println("Vui lòng thử nhập lại thông tin số tín chỉ.");
                    }

                    System.out.print("Nhập ngày bắt đầu (startDate - ví dụ: 25/12/2026): ");
                    String startDate = scanner.nextLine();

                    Subject newSubject = new Subject(code, name, credits, startDate);
                    manager.addSubject(newSubject);
                    break;

                case 3:
                    System.out.print("Nhập mã môn học muốn xóa: ");
                    String codeDelete = scanner.nextLine();
                    manager.removeSubject(codeDelete);
                    break;

                case 4:
                    System.out.print("Nhập tên môn học cần tìm kiếm: ");
                    String searchName = scanner.nextLine();
                    manager.searchByName(searchName);
                    break;

                case 5:
                    manager.filterByCredits();
                    break;

                case 6:
                    System.out.println("Đang tắt chương trình... Tạm biệt!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Lựa chọn không nằm trong phạm vi menu. Hãy chọn lại!");
            }
        }
    }
}