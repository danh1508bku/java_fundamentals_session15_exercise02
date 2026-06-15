import java.util.ArrayList;

public class SubjectManager<T extends Subject> {
    private ArrayList<T> list;

    public SubjectManager() {
        this.list = new ArrayList<>();
    }

    // 1. Thêm môn học mới
    public void addSubject(T subject) {
        list.add(subject);
        System.out.println("Thêm môn học thành công.");
    }

    // 2. Hiển thị danh sách môn học
    public void displaySubjects() {
        if (list.isEmpty()) {
            System.out.println("Danh sách môn học hiện đang trống.");
            return;
        }
        System.out.println("--- DANH SÁCH MÔN HỌC ---");
        for (T sub : list) {
            System.out.println(sub);
        }
    }

    // 3. Xóa môn học theo mã code
    public void removeSubject(String code) {
        boolean found = false;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getCode().equalsIgnoreCase(code)) {
                list.remove(i);
                System.out.println("Đã xóa môn học có mã: " + code);
                found = true;
                break; // Dừng vòng lặp sau khi xóa thành công
            }
        }
        if (!found) {
            System.out.println("Lỗi: Không tìm thấy mã môn học '" + code + "' để xóa!");
        }
    }

    // 4. Tìm kiếm môn học theo tên (Sử dụng cờ boolean)
    public void searchByName(String name) {
        boolean isExist = false;
        for (T sub : list) {
            if (sub.getName().toLowerCase().contains(name.toLowerCase())) {
                System.out.println(sub);
                isExist = true;
            }
        }
        if (!isExist) {
            System.out.println("Không có môn học phù hợp");
        }
    }

    // 5. Lọc môn học theo tín chỉ (credits > 3)
    public void filterByCredits() {
        boolean hasMatch = false;
        System.out.println("Các môn học có số tín chỉ lớn hơn 3:");
        for (T sub : list) {
            if (sub.getCredits() > 3) {
                System.out.println(sub);
                hasMatch = true;
            }
        }
        if (!hasMatch) {
            System.out.println("Không có môn học nào có số tín chỉ > 3.");
        }
    }
}