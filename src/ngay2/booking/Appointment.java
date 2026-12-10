package ngay2.booking;



import java.time.LocalDate;
import java.time.LocalTime;

public class Appointment {
    private static int nextId = 1;            // static: dùng chung để cấp id

    private final int id;                     // final: gán 1 lần, không đổi
    private final Patient patient;                  // has-a: lịch CÓ MỘT bệnh nhân
    private LocalDate date;
    private LocalTime time;
    private String reason;
    private Status status;

    public Appointment(Patient patient, LocalDate date, LocalTime time, String reason) {
        if (patient == null) {
            throw new IllegalArgumentException("Bệnh nhân không được để trống");
        }
        setDate(date);
        setTime(time);
        setReason(reason);
        this.patient = patient;
        this.status = Status.PENDING;         // lịch mới luôn ở trạng thái chờ duyệt
        this.id = nextId++;                   // đặt CUỐI: lịch lỗi không chiếm số id
    }

    public void setDate(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("Ngày không được để trống");
        }
        if (date.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Không đặt lịch trong quá khứ: " + date);
        }
        this.date = date;
    }

    public void setTime(LocalTime time) {
        if (time == null) {
            throw new IllegalArgumentException("Thời gian không được để trống");
        }
        this.time = time;
    }

    public void setReason(String reason) {
        if (reason == null || reason.isBlank()) {
            throw new IllegalArgumentException("Lý do không được để trống");
        }
        this.reason = reason;
    }

    public int getId() { return id; }
    public Patient getPatient() { return patient; }
    public Status getStatus() { return status; }

    public void approve() {
        if (status != Status.PENDING) {
            throw new IllegalStateException("Chỉ duyệt lịch đang chờ duyệt");
        }
        status = Status.APPROVED;
    }
    public void reject() {
        if (status != Status.PENDING) {
            throw new IllegalStateException("Chỉ từ chối lịch đang chờ duyệt");
        }
        status = Status.REJECTED;
    }

    @Override
    public String toString() {
        return String.format("#%d | %s | %s %s | %s | %s",
                id, patient.getName(), date, time, reason, status);
    }

    public static void main(String[] args) {
        Patient an  = new Patient("An", 20, "0123456789");
        Patient chi = new Patient("Chi");

        Appointment a1 = new Appointment(an,  LocalDate.of(2026, 12, 10), LocalTime.of(9, 0),   "Khám tổng quát");
        Appointment a2 = new Appointment(chi, LocalDate.of(2026, 12, 11), LocalTime.of(14, 30), "Đau răng");
        Appointment a3 = new Appointment(an,  LocalDate.of(2026, 12, 12), LocalTime.of(8, 0),   "Tái khám");
        a1.approve();
        a2.reject();
        System.out.println(a1);
        System.out.println(a2);
        System.out.println(a3);
// a1.approve();   ← bật lên: IllegalStateException "Lịch #1 đã APPROVED"
        System.out.println(a1);
        System.out.println(a2);
        System.out.println(a3);
    }
}
