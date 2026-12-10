package D3;



import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Comparator;
import java.util.List;


public class BookingApp {

        public static void main(String[] args) {
            Doctor minh = new Doctor("Minh", "0901234567", "Nội khoa");
            Patients lan = new Patients("Lan", null, 30);
            Patients hung = new Patients("Hùng", null, 45);

            System.out.println(minh);
            System.out.println(lan);
            System.out.println(hung);
            System.out.println(lan.equals(hung));
            Appointment a1 = new Appointment(lan, minh, LocalDate.of(2026, 12, 20), LocalTime.of(9, 0), "Khám tổng quát");
            Appointment a2 = new Appointment(hung, minh, LocalDate.of(2026, 12, 21), LocalTime.of(14, 30), "Đau đầu");
            Appointment a4 = new Appointment(hung, minh, LocalDate.of(2026, 12, 20), LocalTime.of(8, 0), "Sốt");

            a1.approve();
            System.out.println(a1);
            System.out.println(a2);// phải false: bug null phone đã hết

            AppointmentRepository repo = new HashMapAppointmentRepository();
            repo.save(a1);
            repo.save(a2);
            repo.save(a4);
            repo.save(new Appointment(lan, minh, LocalDate.of(2026, 12, 27), LocalTime.of(8, 0), "Tái khám"));

            System.out.println("--- Tất cả ---");
            for (Appointment a : repo.findAll()) System.out.println(a);

            System.out.println("--- Lịch của Lan ---");
            for (Appointment a : repo.findByPatient(lan)) System.out.println(a);

            System.out.println("--- Tìm #2 / #99 ---");
            System.out.println(repo.findById(2));
            try {
                System.out.println(repo.findById(99));
            } catch (AppointmentNotFoundException e) {
                System.out.println("Lỗi: " + e.getMessage());
            }
            List<Appointment> ds = repo.findAll();
            ds.sort(Comparator.comparing(Appointment::getDate)
                    .thenComparing(Appointment::getTime));
            System.out.println("--- Lịch theo thời gian ---");

            for (Appointment a : ds) {
                System.out.println(a);
            }
        }
    }

