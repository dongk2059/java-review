package D3;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class BookingConsole {
    static final Scanner sc = new Scanner(System.in);
    static final AppointmentRepository repo = new HashMapAppointmentRepository();
    static final Doctor minh = new Doctor("Minh", "0901234567", "Nội khoa");
    static final List<Patients> benhNhan = List.of(
            new Patients("Lan", null, 30),
            new Patients("Hùng", null, 45));

    public static void main(String[] args) {
        while (true) {
            System.out.println("""

                    ===== ĐẶT LỊCH KHÁM =====
                    1. Tạo lịch   2. Xem tất cả   3. Duyệt
                    4. Từ chối    5. Xoá          6. Thống kê
                    0. Thoát""");
            int chon = docSo("Chọn: ");
            try {
                switch (chon) {
                    case 1 -> taoLich();
                    case 2 -> xemTatCa();
                    case 3 -> {
                        Appointment a = repo.findById(docSo("Id cần duyệt: "));  // 1. lấy ra
                        a.approve();                                              // 2. sửa (trong RAM)
                        repo.update(a);                                           // 3. lưu xuống kho
                        System.out.println("✅ Đã duyệt");
                    }
                    case 4 ->  {
                        Appointment a = repo.findById(docSo("Id từ chối: "));  // 1. lấy ra
                        a.reject();                                              // 2. sửa (trong RAM)
                        repo.update(a);                                           // 3. lưu xuống kho
                        System.out.println("✅ Đã từ chối");
                    }
                    case 5 -> {

                        repo.deleteById(docSo("Id cần xoá: "));
                        System.out.println("✅ Đã xoá");
                    }
                    case 6 -> thongKe();
                    case 0 -> {
                        System.out.println("Tạm biệt!");
                        return;
                    }
                    default -> System.out.println("Chỉ chọn từ 0 đến 6");
                }
            } catch (RuntimeException e) {
                System.out.println("❌ " + e.getMessage());
            }
        }
    }

    static int docSo(String loiNhac) {
        while (true) {
            System.out.print(loiNhac);
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("❌ Phải nhập số nguyên");
            }

        }
    }

    static void taoLich() {
        for (int i = 0; i < benhNhan.size(); i++) {
            System.out.println((i + 1) + ". " + benhNhan.get(i).getName());
        }
        Patients p = benhNhan.get(docSo("Chọn bệnh nhân: ") - 1);
        System.out.print("Ngày (yyyy-MM-dd): ");
        LocalDate ngay = LocalDate.parse(sc.nextLine().trim());
        System.out.print("Giờ (HH:mm): ");
        LocalTime gio = LocalTime.parse(sc.nextLine().trim());
        System.out.print("Lý do: ");
        String lyDo = sc.nextLine().trim();

        Appointment a = new Appointment(p, minh, ngay, gio, lyDo);
        Appointment saved = repo.save(a);                       // nhận lại bản "đã lưu", có id thật
        System.out.println("✅ Đã tạo lịch #" + saved.getId());  // in id của bản đã lưu
    }

    static void xemTatCa() {
        List<Appointment> ds = repo.findAll();
        if (ds.isEmpty()){
            System.out.println("❌ Chưa có lịch nào");
            return;
        }
        ds.sort(Comparator.comparing(Appointment::getDate)
                .thenComparing(Appointment::getTime));
        for (Appointment a : ds) {
            System.out.println(a);
        }


    }

    static void thongKe() {
        List<Appointment> ds = repo.findAll();

        Map<Status,Long> dem = ds.stream()
                .collect(Collectors.groupingBy(Appointment::getStatus,Collectors.counting()));
        System.out.println("=== Thống kê ===");
        for (Status s : Status.values()) {
            System.out.println(s.getLabel() + ": " + dem.getOrDefault(s,0L));
        }
        System.out.println("Tổng: " + ds.size());
    }
}
